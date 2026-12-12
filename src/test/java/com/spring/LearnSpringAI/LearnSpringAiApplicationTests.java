package com.spring.LearnSpringAI;

import com.spring.LearnSpringAI.services.*;
import org.junit.jupiter.api.Test;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class LearnSpringAiApplicationTests {


	@Autowired
	ChatService chatService;

	@Autowired
	EmbeddingAndVectorService embeddingAndVectorService;

	@Autowired
	RAGService ragService;

	@Autowired
	ChatMemoryRAGService chatMemoryRAGService;

	@Autowired
    WeatherTools weatherTools; //AOP works only if we are using objects. here spring injects a proxy of weathertools as it is intercepted.
	@Test
	void getJoke() {
		System.out.println(chatService.getJoke("Human beings"));
	}

	@Test
	void getVectors()
	{
		 var vectorArray=embeddingAndVectorService.ingestEmbeddedData("This is a big text");
		System.out.println(vectorArray.length);
		 for(var i : vectorArray){
			 System.out.println(i);
		 }
	}

	@Test
	void storeVectorsList()
	{
		embeddingAndVectorService.ingestEmbeddedDataList("123");
	}

	@Test
	void search()
	{
		var array=embeddingAndVectorService.getSimilaritySearch("space");

		for(var i:array )
		{
			System.out.println(i);
		}
	}

	@Test
	void askAI()
	{
		var response= ragService.askAI("tell me about coding shuttle");

		System.out.println(response);
	}

	@Test
	void StorePDFDocChunkEmbeddingsOnce(){

		ragService.StorePDFDocChunkEmbeddingsOnce();
	}

	@Test
	void askAIThroughAdvisors(){

		System.out.println(chatMemoryRAGService.askAIThroughAdvisorChain("can you tell me about weather in London","suprith123"));

	}
	@Test
	void testAOP(){

		System.out.println(weatherTools.getWeatherDetails("London"));

	}



}
