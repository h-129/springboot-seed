package cn.okcl.seed.starategy.impl;

import cn.dev33.satoken.stp.StpUtil;
import cn.okcl.seed.constants.RedisConstant;
import cn.okcl.seed.enums.LoginTypeEnum;
import cn.okcl.seed.enums.ResultCode;
import cn.okcl.seed.expection.BusinessException;
import cn.okcl.seed.mapper.SysUserMapper;
import cn.okcl.seed.model.dto.UserLoginDto;
import cn.okcl.seed.model.entity.SysUser;
import cn.okcl.seed.model.vo.UserLoginVo;
import cn.okcl.seed.starategy.LoginStrategy;
import cn.okcl.seed.utils.BCryptUtils;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class PasswordLoginStrategy implements LoginStrategy {
    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 获取登录类型
     *
     * @return 登录类型
     */
    @Override
    public String getLoginType() {
        return LoginTypeEnum.PASSWORD.getType();
    }

    /**
     * 登录
     *
     * @param userLoginDto 登录参数
     * @return 登录结果
     */
    @Override
    public UserLoginVo login(UserLoginDto userLoginDto) {
        String username = userLoginDto.getUsername();
        String password = userLoginDto.getPassword();
        String uuid = userLoginDto.getUuid();
        String code = userLoginDto.getCode();
        if (uuid == null || code == null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "请输入验证码");
        }
        //校验验证码
        String redisKey = RedisConstant.LOGIN_CODE_KEY + uuid;
        String redisCode = (String) redisTemplate.opsForValue().get(redisKey);
        if (redisCode == null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "验证码已过期");
        }
        if (!redisCode.equals(userLoginDto.getCode())) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "验证码错误");
        }
        if (username == null || password == null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "用户名或密码不能为空");
        }
        LambdaQueryWrapper<SysUser> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(SysUser::getUsername, username);
        SysUser sysUser = sysUserMapper.selectOne(queryWrapper);
        if (sysUser == null) {
            throw new BusinessException(ResultCode.LOGIN_FAILED);
        }
        if (!BCryptUtils.matches(password, sysUser.getPassword())) {
            throw new BusinessException(ResultCode.LOGIN_FAILED);
        }
        Long userId = sysUser.getId();
        //调用sa-token登录
        StpUtil.login(userId);
        UserLoginVo userLoginVo = new UserLoginVo();
        userLoginVo.setToken(StpUtil.getTokenInfo().getTokenValue());
        return userLoginVo;
    }
}
