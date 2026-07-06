package cn.okcl.seed.utils;

import cn.okcl.seed.enums.ResultCode;
import cn.okcl.seed.expection.BusinessException;
import lombok.experimental.UtilityClass;

/**
 * 异常处理工具
 */
@UtilityClass
public class ThrowUtils {
    /**
     * 条件成立则抛出异常
     *
     * @param condition        条件
     * @param runtimeException 异常
     */
    public static void throwIf(boolean condition, RuntimeException runtimeException) {
        if (condition) {
            throw runtimeException;
        }
    }

    /**
     * 条件成立则抛出异常
     *
     * @param condition  条件
     * @param resultCode 错误码
     */
    public static void throwIf(boolean condition, ResultCode resultCode) {
        throwIf(condition, new BusinessException(resultCode));
    }

    /**
     * 条件成立则抛出异常
     *
     * @param condition  条件
     * @param resultCode 错误码
     * @param message    错误信息
     */
    public static void throwIf(boolean condition, ResultCode resultCode, String message) {
        throwIf(condition, new BusinessException(resultCode, message));
    }
}