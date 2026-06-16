package cn.okcl.seed.model.dto;

import lombok.Data;

@Data
public class UserLoginDto {
    private String username;
    private String password;
    private String loginType; // 登录类型
    private String uuid;// 验证码 uuid
    private String code;// 验证码 值
}
