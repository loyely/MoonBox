/*
Copyright 2022 vivo Communication Technology Co., Ltd.

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
 */
package com.vivo.internet.moonbox.redis.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * JEDIS 的属性配置，支持集群模式和单机模式
 * 集群模式：配置 clusterNodes（多个节点用逗号分隔）
 * 单机模式：配置 host、port、database
 * 默认无密码方式，可以更改配置
 */
@Data
@Component
@ConfigurationProperties(prefix = "spring.redis")
public class RedisProperties {

    private int    expireSeconds;
    
    // 集群模式配置
    private String clusterNodes;
    
    // 单机模式配置
    private String host;
    private int    port = 6379;
    private int    database = 0;
    private String password = null;
    
    // 超时配置
    private int    commandTimeout = 2000;
    private int    connectionTimeout = 2000;
}