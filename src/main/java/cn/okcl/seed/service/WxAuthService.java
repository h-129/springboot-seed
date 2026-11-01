package cn.okcl.seed.service;

import cn.okcl.seed.model.vo.UserLoginVo;

public interface WxAuthService {
    /**
     * 获取微信授权二维码
     *
     * @return 微信授权二维码
     */
    String getWxQrCode();

    /**
     * 微信登录
     *
     * @param code 微信登录code
     * @param uuid 验证码 uuid
     * @return 登录信息
     */
    UserLoginVo login(String code, String uuid);
}
