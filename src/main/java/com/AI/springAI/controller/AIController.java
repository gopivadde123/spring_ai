package com.AI.springAI.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.AssistantMessage;
import org.springframework.ai.chat.metadata.ChatResponseMetadata;
import org.springframework.ai.chat.metadata.Usage;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.model.Generation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AIController {
    private ChatClient chatClient;

    public AIController(ChatClient.Builder chatBuilder) {
        this.chatClient = chatBuilder.build();
    }

    @GetMapping("/ai")
    public String prompt(@RequestParam String message) {
        return chatClient.prompt(message)
                .call()
                .content();
    }

    @GetMapping("/chat")
    public String chat(@RequestParam String message) {
        ChatResponse chatResponse = chatClient.prompt(message)
                .call()
                .chatResponse();
        return chatResponse.getResult().getOutput().getText();
    }

    @GetMapping("/chat2")
    public String chat2(@RequestParam String message) {
        ChatResponse response = chatClient.prompt(message)
                .call()
                .chatResponse();
        System.out.println("Chat Response : " + response);
        Generation generation = response.getResult();
        AssistantMessage assistantMessage = generation.getOutput();
        // Get the Actual AI Response
        String answer = assistantMessage.getText();
        // Get response Metadata
        ChatResponseMetadata metadata = response.getMetadata();
        // Get Usage
        Usage usage = metadata.getUsage();
        System.out.println("Answer : " + answer);
        System.out.println("Chat Response Metadata : " + metadata);
        System.out.println("Model : " + metadata.getModel());
        System.out.println("Usage : " + usage);
        return answer;
    }
}
