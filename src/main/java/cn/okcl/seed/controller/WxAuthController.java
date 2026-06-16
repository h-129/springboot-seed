package cn.okcl.seed.controller;

import cn.okcl.seed.common.Result;
import cn.okcl.seed.model.vo.UserLoginVo;
import cn.okcl.seed.service.WxAuthService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 微信授权控制器
 */
@RestController
@RequestMapping("/auth/wx")
public class WxAuthController {

    @Resource
    private WxAuthService wxAuthService;

    /**
     * 获取微信授权二维码
     *
     * @return 微信授权二维码
     */
    @GetMapping("/qrcode")
    public Result<String> getQrCode() {
        return Result.success(wxAuthService.getWxQrCode());
    }

    /**
     * 微信登录
     *
     * @param code  微信登录code
     * @param state 验证码 uuid
     * @return 登录信息
     */
    @GetMapping("/callback")
    public Result<UserLoginVo> login(@RequestParam("code") String code, @RequestParam("state") String state) {
        return Result.success(wxAuthService.login(code, state));
    }

    /**
     * 微信回调检查
     *
     * @param signature 微信签名
     * @param timestamp 时间戳
     * @param nonce     随机数
     * @param echostr   随机字符串
     * @return 随机字符串
     */
    @GetMapping("check")
    public String wxCheck(@RequestParam("signature") String signature,
                          @RequestParam("timestamp") String timestamp,
                          @RequestParam("nonce") String nonce,
                          @RequestParam("echostr") String echostr
    ) {
        return echostr;
    }
}
