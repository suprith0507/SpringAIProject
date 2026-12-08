package com.spring.LearnSpringAI.services;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient chatClient;

    public String getJoke(String matter){

       return chatClient.prompt().user("give me a joke about "+matter).call().content();

    }
}
