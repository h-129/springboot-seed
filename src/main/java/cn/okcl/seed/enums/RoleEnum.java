package cn.okcl.seed.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 角色枚举
 */
@Getter
@AllArgsConstructor
public enum RoleEnum {
    USER("user", "普通用户"),
    ADMIN("admin", "管理员");
    private final String role;
    private final String desc;

    /**
     * 根据角色获取枚举
     */
    public static RoleEnum getByRole(String role) {
        for (RoleEnum value : RoleEnum.values()) {
            if (value.getRole().equals(role)) {
                return value;
            }
        }
        return null;
    }
}
