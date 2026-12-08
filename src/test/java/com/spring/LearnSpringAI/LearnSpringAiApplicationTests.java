package com.spring.LearnSpringAI;

import com.spring.LearnSpringAI.services.ChatService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LearnSpringAiApplicationTests {


	@Autowired
	ChatService chatService;
	@Test
	void getJoke() {
		System.out.println(chatService.getJoke("Human beings"));
	}

}
