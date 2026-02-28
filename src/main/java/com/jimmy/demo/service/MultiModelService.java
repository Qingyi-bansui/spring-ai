package com.jimmy.demo.service;

import jakarta.annotation.Resource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.api.OpenAiApi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @author Jimmy
 * @date 2026/2/28 12:25
 * @description
 */
@Service
public class MultiModelService {

    private static final Logger logger = LoggerFactory.getLogger(MultiModelService.class);

    @Resource
    private OpenAiChatModel baseChatModel;

    @Resource
    private OpenAiApi openAiApi;

    public void multiClientFlow() {
        try {
            record ActorFilms(String actor, List<String> movies) {}
        } catch (Exception e) {}
    }

}
