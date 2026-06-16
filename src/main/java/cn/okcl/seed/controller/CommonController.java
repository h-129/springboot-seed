package cn.okcl.seed.controller;

import cn.okcl.seed.common.Result;
import cn.okcl.seed.model.vo.CaptchaVo;
import cn.okcl.seed.service.CommonService;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 通用控制器
 */
@RestController
@RequestMapping("/common")
public class CommonController {
    @Resource(name = "commonServiceImpl")
    private CommonService commonService;

    /**
     * 生成验证码
     */
    @GetMapping("/captcha")
    public Result<CaptchaVo> captcha() {
        return Result.success(commonService.generateCaptcha());
    }
}
