package com.jimmy.demo.example;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Scanner;

/**
 * @author Jimmy
 * @date 2026/2/28 10:37
 * @description
 */
@Configuration
public class ChatClientExample {

    /**
     * 一启动就会进入这个， 注释掉@Bean就不会了
     * @param openAiChatClient 指定的客户端
     * @return 启动
     */
//    @Bean
    public CommandLineRunner cil(@Qualifier("openAiChatClient") ChatClient openAiChatClient) {
        return args -> {
            var scanner = new Scanner(System.in);
            ChatClient chat;

            // Model selection
            System.out.println("\nSelect your AI model:");
            System.out.println("1. OpenAI");
            System.out.println("2. Anthropic");
            System.out.print("Enter your choice (1 or 2): ");

            String trim = scanner.nextLine().trim();

            if (trim.equals("1")) {
                chat = openAiChatClient;
                System.out.println("Using OpenAI model.");
            } else {
                chat = openAiChatClient;
                System.out.println("No other model To use. Default Using OpenAI model.");
            }

            // Use the selected chat client
            System.out.print("\nEnter your question: ");
            String input = scanner.nextLine();
            String response = chat.prompt(input).call().content();
            System.out.println("ASSISTANT: " + response);

            scanner.close();
        };
    }
}
