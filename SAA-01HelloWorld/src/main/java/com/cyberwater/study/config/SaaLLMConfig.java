package com.cyberwater.study.config;

import com.alibaba.cloud.ai.dashscope.api.DashScopeApi;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SaaLLMConfig {

    @Value("${spring.ai.dashscope.api-key}")
    private String apiKey;

    @Bean
    public DashScopeApi dashScopeApi() {
        return new DashScopeApi.Builder().apiKey(apiKey).build();
    }

   /* @Bean
    public DashScopeApi dashScopeApi() {
        return new DashScopeApi.Builder().apiKey(System.getenv("qwen-api-key")).build();
    }*/


}
