package cn.okcl.seed.service;

import cn.okcl.seed.model.vo.CaptchaVo;

public interface CommonService {
    /**
     * 生成验证码
     *
     * @return 验证码
     */
    CaptchaVo generateCaptcha();
}
