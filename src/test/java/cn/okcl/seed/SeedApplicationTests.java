package cn.okcl.seed;

import cn.hutool.core.io.FileUtil;
import cn.hutool.extra.qrcode.QrCodeUtil;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SeedApplicationTests {

    @Test
    void contextLoads() {
        QrCodeUtil.generate("https://github.com/h-129", 300, 300, FileUtil.file("F:\\头像\\qrcode.png"));
    }

}
