package com.jimmy.demo.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author Jimmy
 * @date 2026/2/27 15:33
 * @description
 */
@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {
        // 这里你可以进行各种定制，比如设置默认的 System Message
        return builder.build();
    }

}
