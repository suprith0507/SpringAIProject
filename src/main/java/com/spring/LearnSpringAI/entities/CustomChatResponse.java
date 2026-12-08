package com.spring.LearnSpringAI.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

@Component
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CustomChatResponse {

   private String category;
    private String jokeText;
    private Double jokeScore;
    private Boolean isNSFW;
}
