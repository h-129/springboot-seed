package cn.okcl.seed.enums;

import lombok.Getter;

/**
 * 响应码实体类
 */
@Getter
public enum ResultCode {
    SUCCESS(200, "ok"),
    BAD_REQUEST(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录或登录已过期"),
    FORBIDDEN(403, "权限不足"),
    NOT_FOUND(404, "资源不存在"),
    INTERNAL_ERROR(500, "服务器内部错误"),
    // 用户模块 10001~10999
    LOGIN_FAILED(10001, "账号或密码错误"),
    ACCOUNT_DISABLED(10002, "账号已被禁用"),
    ACCOUNT_NOT_FOUND(10003, "账号不存在"),
    USERNAME_ALREADY_EXISTS(10004, "用户名已存在");
    private final int code;
    private final String msg;

    ResultCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }
}
