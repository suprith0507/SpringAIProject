package com.spring.LearnSpringAI.services;

import com.spring.LearnSpringAI.entities.CustomChatResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient chatClient;


    public String getJoke(String matter){
//     method1A: passing user prompt alone and sticking to content() method to get the string output

//       return chatClient.prompt().
//               user("give me a joke about "+matter).call().content();

        //method1B : passing system prompt and user prompt

//        return chatClient.prompt().
//                system("you are a sarcastic joker. give me joke in only one line"). //system prompt
//                user("give me a joke about "+matter). //user prompt
//                call().
//                content();

        // method1C : passing multiple line input.
     /*   String promptTemplate = """
                you are a sarcastic joker
                give me joke in only one line
                you will not give me a joke about politics
                give me a joke about {matter}
                """;
        PromptTemplate promptTemplate1 =new PromptTemplate(promptTemplate);
        String textToBeRendered =promptTemplate1.render(Map.of("matter",matter));
        return chatClient.prompt().
                          user(textToBeRendered).  //observe there is no system prompt here.
                          call().content();
                          */

        //method2: using ChatClientResponse
        /*var response= chatClient.prompt().user("give me a joke about "+matter).call().chatClientResponse();
        return response.chatResponse().getResult().getOutput().getText();*/

        //passing req interceptors to capture logs

//       return chatClient.prompt().
//                advisors( new SimpleLoggerAdvisor()).
//                user("give me a joke about "+matter).call().content();*/

        //using entity to map the response to custom entity

      var response=  chatClient.prompt().user("give me a joke about "+matter).call().entity(CustomChatResponse.class);
      return response.jokeText(); // since CustomChatResponse is a record we dont have to use getfield() only field() is enough
    }
}
