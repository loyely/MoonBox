package com.vivo.internet.moonbox.redis.config;

import org.springframework.boot.autoconfigure.condition.ConditionOutcome;
import org.springframework.boot.autoconfigure.condition.SpringBootCondition;
import org.springframework.context.annotation.Condition;
import org.springframework.context.annotation.ConditionContext;
import org.springframework.core.env.Environment;
import org.springframework.core.type.AnnotatedTypeMetadata;

import java.util.regex.Pattern;

/**
 * Redis 配置条件判断
 * 支持两种模式：
 * 1. 集群模式：当配置了 spring.redis.clusterNodes 且符合 IP:PORT 格式时z
 * 2. 单机模式：当配置了 spring.redis.host 时
 */
public class RedisPropCondition extends SpringBootCondition implements Condition {

    //IP-PORT 校验（集群模式）
    private static final String IP_PORT_PATTERN =
            "^((\\d{1,3}\\.){3}\\d{1,3}:\\d{1,5},)*(\\d{1,3}\\.){3}\\d{1,3}:\\d{1,5}$";

    /**
     * 获取匹配结果
     *
     * @param context 条件上下文
     * @param metadata 注释类型元数据
     * @return 匹配结果
     */
    @Override
    public ConditionOutcome getMatchOutcome(ConditionContext context, AnnotatedTypeMetadata metadata) {
        Environment env = context.getEnvironment();
        
        // 优先检查集群模式配置
        String clusterNodes = env.getProperty("spring.redis.clusterNodes");
        if (clusterNodes != null && !clusterNodes.trim().isEmpty()) {
            return new ConditionOutcome(Pattern.matches(IP_PORT_PATTERN, clusterNodes), 
                "集群模式配置：" + clusterNodes);
        }
        
        // 检查单机模式配置
        String host = env.getProperty("spring.redis.host");
        if (host != null && !host.trim().isEmpty()) {
            return new ConditionOutcome(true, "单机模式配置：" + host);
        }
        
        // 都没有配置，条件不满足
        return new ConditionOutcome(false, "未配置 Redis 连接信息（需要配置 clusterNodes 或 host）");
    }
}
