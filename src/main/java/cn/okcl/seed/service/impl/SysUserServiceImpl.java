package cn.okcl.seed.service.impl;

import cn.okcl.seed.factory.LoginStrategyFactory;
import cn.okcl.seed.mapper.SysUserMapper;
import cn.okcl.seed.model.dto.UserLoginDto;
import cn.okcl.seed.model.entity.SysUser;
import cn.okcl.seed.model.vo.UserLoginVo;
import cn.okcl.seed.service.SysUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

/**
 * @author 20846
 * &#064;description  针对表【sys_user】的数据库操作Service实现
 * &#064;createDate  2026-06-15 19:21:22
 */
@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
    /**
     * 登录策略工厂
     */
    @Resource
    private LoginStrategyFactory loginStrategyFactory;

    /**
     * 用户登录
     *
     * @param userLoginDto 登录信息
     * @return 登录信息
     */
    @Override
    public UserLoginVo login(UserLoginDto userLoginDto) {
        String loginType = userLoginDto.getLoginType();
        return loginStrategyFactory.getStrategy(loginType).login(userLoginDto);
    }
}




