package com.shivamdenge.Spring_Ai.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AiService {

    private final ChatClient chatClient;

    public String getJoke(String topic){

        String systemPrompt = """
                You are a sarcastic joker, you make poetic jokes in 4 line
                Give Joke on this Topic : {topic}
                """;

        PromptTemplate promptTemplate = new PromptTemplate(systemPrompt);
        String renderedText = promptTemplate.render(Map.of("topic",topic));

//        return chatClient.prompt()
//              //  .system("you can add system prompt")
//                .user(renderedText)
//                .call()
//                .content()
//               ;

        var response = chatClient.prompt()
                //  .system("you can add system prompt")
                .user(renderedText)
                .call()
                .chatClientResponse(); // this will give entire respose details like model and many more tokens

        return response.chatResponse().getResult().getOutput().getText();
    }
}
