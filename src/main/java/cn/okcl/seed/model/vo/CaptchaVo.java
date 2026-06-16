package cn.okcl.seed.model.vo;

import lombok.Data;

@Data
public class CaptchaVo {
    private String uuid; // 验证码的uuid
    private String img;// 验证码图片
}
