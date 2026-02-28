package com.jimmy.demo.controller;

import com.jimmy.demo.example.ChatClientExample;
import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author Jimmy
 * @date 2026/2/27 14:58
 * @description 聊天客户端
 */
@RestController
public class MyController {

    private final ChatClient chatClient;

    public MyController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @Resource
    private ChatClientExample chatClientExample;

    @GetMapping("/ai")
    public String generation(String userInput) {
        return this.chatClient.prompt()
                .user(userInput)
                .call()
                .content();
    }

}
