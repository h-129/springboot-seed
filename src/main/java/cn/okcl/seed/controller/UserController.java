package cn.okcl.seed.controller;

import cn.okcl.seed.common.Result;
import cn.okcl.seed.model.dto.UserLoginDto;
import cn.okcl.seed.model.vo.UserLoginVo;
import cn.okcl.seed.service.SysUserService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用户登录
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Resource
    private SysUserService sysUserService;

    /**
     * 用户登录
     */
    @PostMapping("/login")
    public Result<UserLoginVo> login(@RequestBody UserLoginDto userLoginDto) {
        return Result.success(sysUserService.login(userLoginDto));
    }
}
