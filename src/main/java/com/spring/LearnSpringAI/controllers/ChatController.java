package com.spring.LearnSpringAI.controllers;

import com.spring.LearnSpringAI.services.WeatherTools;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(path="/chats")
public class ChatController {

    private final ChatClient chatClient;
    private final WeatherTools weatherTools;
    private final ChatMemory chatMemory;

    @PostMapping(path="/askAI")
    public String chatWithModel(@RequestBody String Prompt , @RequestParam String userId){

         return chatClient.prompt().
                 advisors( new SimpleLoggerAdvisor() ,
                         MessageChatMemoryAdvisor.builder(chatMemory).
                                                  conversationId(userId).
                                                   build()).
                 system("talk to the user in a very friendly and interactive manner").
                 user(Prompt).
                 tools(weatherTools).
                 call().
                 content();

    }
}
