package cn.okcl.seed.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum LoginTypeEnum {
    PASSWORD("password", "密码登录"),
    WECHAT("wechat", "微信登录");
    private final String type;
    private final String desc;

    public static LoginTypeEnum getByType(String type) {
        for (LoginTypeEnum value : LoginTypeEnum.values()) {
            if (value.getType().equals(type)) {
                return value;
            }
        }
        return null;
    }
}
