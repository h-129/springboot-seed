package cn.okcl.seed.starategy.impl;

import cn.okcl.seed.enums.RoleEnum;
import cn.okcl.seed.mapper.SysUserMapper;
import cn.okcl.seed.model.entity.SysUser;
import cn.okcl.seed.utils.BCryptUtils;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;

@SpringBootTest
class PasswordLoginStrategyTest {
    @Resource
    private SysUserMapper sysUserMapper;

    @Test
    void login() {
    }

    @Test
    void initAdmin() {
        SysUser sysUser = new SysUser();
        sysUser.setUsername("admin");
        sysUser.setPassword(BCryptUtils.encode("123456"));
        sysUser.setAvatar("https://cube.elemecdn.com/0/88/03b0d39583f48206768a7534e55bcpng.png");
        sysUser.setEmail("admin@example.com");
        sysUser.setPhone("12345678901");
        sysUser.setGender(1);
        sysUser.setRole(RoleEnum.ADMIN.getRole());
        Date date = new Date();
        sysUser.setCreateTime(date);
        sysUser.setUpdateTime(date);
        sysUserMapper.insert(sysUser);
    }
}