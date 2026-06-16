package cn.okcl.seed.factory;

import cn.okcl.seed.enums.ResultCode;
import cn.okcl.seed.expection.BusinessException;
import cn.okcl.seed.starategy.LoginStrategy;
import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 登录策略工厂
 *
 */
@Component
@Slf4j
public class LoginStrategyFactory {
    /**
     * 登录策略实现
     */
    @Resource
    private List<LoginStrategy> strategies;
    /**
     * 登录策略实现
     */
    private Map<String, LoginStrategy> strategyMap;

    /**
     * 初始化
     */
    @PostConstruct
    public void init() {
        log.info("开始初始化登录策略工厂，发现 {} 个策略实现", strategies.size());
        strategyMap = new HashMap<>();
        for (LoginStrategy strategy : strategies) {
            String loginType = strategy.getLoginType();
            strategyMap.put(loginType, strategy);
            log.info("注册登录策略: {} -> {}", loginType, strategy.getClass().getSimpleName());
        }

        log.info("登录策略工厂初始化完成，可用策略: {}", strategyMap.keySet());
    }

    /**
     * 获取登录策略
     *
     * @param loginType 登录类型
     * @return 登录策略
     */
    public LoginStrategy getStrategy(String loginType) {
        LoginStrategy strategy = strategyMap.get(loginType);
        if (strategy == null) {
            throw new BusinessException(ResultCode.BAD_REQUEST, "不支持的登录类型: " + loginType);
        }
        return strategy;
    }
}
