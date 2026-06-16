package cn.okcl.seed.handler;

import cn.okcl.seed.common.Result;
import cn.okcl.seed.enums.ResultCode;
import cn.okcl.seed.expection.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * 业务异常
     *
     * @param e 异常对象
     * @return 统一结果
     */
    @ExceptionHandler(value = BusinessException.class)
    public Result<?> businessException(BusinessException e) {
        log.info("捕获到业务异常: {}", e.getMsg());
        return Result.error(e.getResultCode(), e.getMsg());
    }

    /**
     * 运行时异常
     *
     * @param e 异常对象
     * @return 统一结果
     */
    @ExceptionHandler(value = RuntimeException.class)
    public Result<?> runtimeException(RuntimeException e) {
        log.info("捕获到运行时异常: {}", e.getMessage());
        return Result.error(ResultCode.INTERNAL_ERROR, e.getMessage());
    }

}
