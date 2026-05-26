package ma.enset.digitalbanking.controller;

import ma.enset.digitalbanking.aiagent.AIAgent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final AIAgent aiAgent;

    public ChatController(AIAgent aiAgent) {
        this.aiAgent = aiAgent;
    }

    @GetMapping("/chat")
    public String ask(@RequestParam String question) {
        return aiAgent.askAi(question);
    }
}
