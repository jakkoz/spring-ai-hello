package com.example.ai.web;

import com.example.ai.agent.DateTimeTools;
import com.example.ai.agent.WeatherService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.SystemMessage;
import org.springframework.ai.chat.messages.UserMessage;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class AgentController {

    private final ChatClient chat;

    public AgentController(ChatModel chatModel) {
        this.chat = ChatClient.create(chatModel);
    }

    /**
     * Przykład:
     *   GET /ask?q=Ustaw budzik za 10 minut i powiedz jaka jest pogoda w Warszawie
     */
    @GetMapping("/ask")
    public String ask(@RequestParam("q") String question,
                      DateTimeTools dateTimeTools,
                      WeatherService weatherService) {
        Prompt prompt = new Prompt(List.of(
                new SystemMessage("""
            Jesteś pomocnym agentem. 
            Gdy potrzebujesz aktualnego czasu lub danych pogodowych, 
            użyj dostępnych narzędzi. Odpowiadaj zwięźle po polsku.
            """),
                new UserMessage(question)
        ));

        return chat
                .prompt(prompt)
                .tools(dateTimeTools, weatherService)
                .call()
                .content();
    }
}