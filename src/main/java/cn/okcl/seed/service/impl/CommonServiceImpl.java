package cn.okcl.seed.service.impl;

import cn.hutool.captcha.CaptchaUtil;
import cn.hutool.captcha.LineCaptcha;
import cn.hutool.captcha.generator.RandomGenerator;
import cn.hutool.core.util.IdUtil;
import cn.okcl.seed.constants.RedisConstant;
import cn.okcl.seed.model.vo.CaptchaVo;
import cn.okcl.seed.service.CommonService;
import jakarta.annotation.Resource;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.concurrent.TimeUnit;

@Service
public class CommonServiceImpl implements CommonService {
    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 生成验证码
     *
     * @return 验证码
     */
    @Override
    public CaptchaVo generateCaptcha() {
        //生成验证码
        //定义图形验证码的长和宽
        RandomGenerator randomGenerator = new RandomGenerator("0123456789", 4);
        LineCaptcha lineCaptcha = CaptchaUtil.createLineCaptcha(200, 100);
        lineCaptcha.setGenerator(randomGenerator);
        String code = lineCaptcha.getCode();//验证码结果
        String uuid = IdUtil.simpleUUID();//唯一标识符
        String key = RedisConstant.LOGIN_CODE_KEY + uuid;
        Long expire = RedisConstant.LOGIN_CODE_TTL;//过期时间
        //将验证码保存到redis中 5分钟过期
        redisTemplate.opsForValue().set(key, code, expire, TimeUnit.MINUTES);
        CaptchaVo captchaVo = new CaptchaVo();
        captchaVo.setImg(lineCaptcha.getImageBase64Data());
        captchaVo.setUuid(uuid);
        return captchaVo;
    }
}
