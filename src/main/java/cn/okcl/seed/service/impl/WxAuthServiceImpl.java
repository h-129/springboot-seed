package cn.okcl.seed.service.impl;

import cn.hutool.core.util.IdUtil;
import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import cn.okcl.seed.model.vo.UserLoginVo;
import cn.okcl.seed.service.WxAuthService;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

@Service
@Slf4j
public class WxAuthServiceImpl implements WxAuthService {
    @Value("${wx.appId}")
    private String appId;
    @Value("${wx.appSecret}")
    private String appSecret;
    @Value("${wx.callBack}")
    private String callBack;

    /**
     * 获取微信授权二维码
     *
     * @return 微信授权二维码
     */
    @Override
    public String getWxQrCode() {
        //生成uuid
        String uuid = IdUtil.simpleUUID();
        String redirectUri = callBack + "/auth/wx/callback";
        //对redirect_uri进行URL编码
        String encodedUri = URLEncoder.encode(redirectUri, StandardCharsets.UTF_8);
        String qrCodeUrl = String.format("https://open.weixin.qq.com/connect/qrconnect?appid=%s&redirect_uri=%s&response_type=code&scope=snsapi_login&state=%s#wechat_redirect",
                appId, encodedUri, uuid
        );//二维码中的微信认证地址
        QrConfig config = new QrConfig(200, 200);
        config.setErrorCorrection(ErrorCorrectionLevel.L);
        return QrCodeUtil.generateAsBase64(qrCodeUrl, config, QrCodeUtil.QR_TYPE_SVG);
    }

    /**
     * 微信登录
     *
     * @param code 微信登录code
     * @param uuid 验证码 uuid
     * @return 登录信息
     */
    @Override
    public UserLoginVo login(String code, String uuid) {
        log.info("微信登录code: {}, uuid: {}", code, uuid);
        UserLoginVo userLoginVo = new UserLoginVo();
        userLoginVo.setToken("wx_token");
        return userLoginVo;
    }
}
