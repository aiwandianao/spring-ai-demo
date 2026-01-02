package com.example.options;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.zhipuai.ZhiPuAiChatOptions;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OptionsController {

    private final ChatClient chatClient;

    public OptionsController(ChatClient.Builder builder) {

        ZhiPuAiChatOptions options = ZhiPuAiChatOptions.builder()
                .temperature(1.0)
                .maxTokens(100)
                .build();

        this.chatClient = builder
                .defaultOptions(options)
                .build();
    }

    @GetMapping("/options")
    public ChatResponse options() {
        return chatClient.prompt()
                .user("1+12为什么等于13")
                .call()
                .chatResponse();
    }

}
