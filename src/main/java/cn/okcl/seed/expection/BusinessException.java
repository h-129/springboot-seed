package cn.okcl.seed.expection;

import cn.okcl.seed.enums.ResultCode;
import lombok.Getter;

/**
 * 自定义异常
 */
@Getter
public class BusinessException extends RuntimeException {
    /**
     * 异常码
     */
    private final int code;
    /**
     * 异常信息
     */
    private final String msg;
    /**
     * 错误枚举类
     */
    private ResultCode resultCode;

    /**
     * 自定义异常及其信息
     *
     * @param code 错误码
     * @param msg  错误信息
     */
    public BusinessException(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    /**
     * 使用自带的异常
     *
     * @param resultCode 错误枚举类
     */
    public BusinessException(ResultCode resultCode) {
        this.resultCode = resultCode;
        this.code = resultCode.getCode();
        this.msg = resultCode.getMsg();
    }

    /**
     * 使用自带的异常，并自定义信息
     *
     * @param resultCode 错误枚举类
     * @param msg        自定义信息
     */
    public BusinessException(ResultCode resultCode, String msg) {
        this.resultCode = resultCode;
        this.code = resultCode.getCode();
        this.msg = msg;
    }
}
