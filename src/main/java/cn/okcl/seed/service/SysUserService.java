package cn.okcl.seed.service;

import cn.okcl.seed.model.dto.UserLoginDto;
import cn.okcl.seed.model.entity.SysUser;
import cn.okcl.seed.model.vo.UserLoginVo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * @author 20846
 * @description 针对表【sys_user】的数据库操作Service
 * @createDate 2026-06-15 19:21:22
 */
public interface SysUserService extends IService<SysUser> {
    /**
     * 用户登录
     *
     * @param userLoginDto 登录信息
     * @return 登录信息
     */
    UserLoginVo login(UserLoginDto userLoginDto);
}
