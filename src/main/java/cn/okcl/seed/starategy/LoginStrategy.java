package cn.okcl.seed.starategy;

import cn.okcl.seed.model.dto.UserLoginDto;
import cn.okcl.seed.model.vo.UserLoginVo;

/**
 * 登录策略接口
 */
public interface LoginStrategy {
    /**
     * 获取登录类型
     *
     * @return 登录类型
     */
    String getLoginType();

    /**
     * 登录
     *
     * @param userLoginDto 登录参数
     * @return 登录结果
     */
    UserLoginVo login(UserLoginDto userLoginDto);
}
