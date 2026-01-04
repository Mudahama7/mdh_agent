package mcp_client.controller;

import lombok.AllArgsConstructor;
import mcp_client.agent.AiAgent;
import mcp_client.output.AiResponse;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/bot/")
@CrossOrigin(origins = "http://localhost:3000")
public class AiAgentController {

    private final AiAgent aiAgent;

    @GetMapping("/chat_with_agent")
    public AiResponse chatWithAgent(String query){
        return aiAgent.askQuestion(query);
    }

}
