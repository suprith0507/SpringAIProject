package com.spring.LearnSpringAI.services;

import com.spring.LearnSpringAI.advisors.TokenCountAdvisor;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.VectorStoreChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ChatMemoryRAGService {

    private final ChatClient chatClient;
    private final EmbeddingModel embeddingModel;
    private final VectorStore vectorStore;
    private final ChatMemory chatMemory;

    public String askAIThroughAdvisorChain(String userInput, String userId) {
      String systemPrompt= """
              You are a helpful AI assistant.
              
              Rules:
              1. Answer in a simple and easy-to-understand manner.
              2. Keep responses concise unless the user asks for more details.
              3. Use bullet points where appropriate.
              4. If you don't know something, say so honestly.
              5. Be polite and professional.
              """;
        return chatClient.prompt().
                system(systemPrompt).
                user(userInput).
                advisors(

                        //advisor chain is like a filter chain that will get added one by one in the order we define
                        //ouput of the first advisor will be passed as the input to the second advisor in the chain
                        //advisors can intercept the request and also response from the model


                        //simple logging advisor for showing the debugging logs of the chat client
                        new SimpleLoggerAdvisor(),

                        //SafeGuardAdvisor to filter out sensitive content before it reaches out to the

                        new SafeGuardAdvisor(List.of("Politics", "Gaming")),

                        //MessageChatMessageAdvisor for short term memory storage(like top k conversations of the user) and augumenting it before calling the model
                        MessageChatMemoryAdvisor.builder(chatMemory).
                                conversationId(userId).
                                build(),

                        //VectorStoreChatMessageAdvisor for storing long term like k years of user data and augumenting it before calling the model
                        VectorStoreChatMemoryAdvisor.builder(vectorStore).
                                conversationId(userId).
                                defaultTopK(10).
                                build(),

                        //QuestionAnswerAdvisor for making the model use our training data along with the above auguments to respond. It will not use its own model data to respond if we add this
                        QuestionAnswerAdvisor.builder(vectorStore).
                                searchRequest(SearchRequest.builder().
                                        similarityThreshold(0.5).
                                        filterExpression("file_name == 'faqs.pdf'").topK(4).build()).build(),

                        //CustomAdvisor to add our own logic and augument it before or after invoking the model
                        new TokenCountAdvisor()
                ).
                call().
                content();
    }
}