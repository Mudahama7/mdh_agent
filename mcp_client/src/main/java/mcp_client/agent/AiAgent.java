package mcp_client.agent;

import mcp_client.output.AiResponse;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.image.ImageModel;
import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.retry.NonTransientAiException;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.stereotype.Service;

@Service
public class AiAgent {

    private final ChatClient chatClient;
    private final ImageModel imageModel;

    public AiAgent(ChatClient.Builder builder, ToolCallbackProvider toolCallbackProvider, ImageModel imageModel) {
        this.imageModel = imageModel;
        this.chatClient = builder
                .defaultSystem("Reponds à l'utilisateur en te servant des tools à ta disposition, formates ta réponse avec du markdown ")
                .defaultToolCallbacks(toolCallbackProvider)
                .defaultAdvisors(MessageChatMemoryAdvisor
                        .builder(MessageWindowChatMemory.builder().build()).build())
                .build();
    }


    public AiResponse askQuestion(String query) {
        if (query.toLowerCase().contains("image")
                || query.toLowerCase().contains("dessine")
                || query.toLowerCase().contains("traces")
                || query.toLowerCase().contains("génère une image"))
        {
            try {
                String imageUrl = generateImage(query);
                return new AiResponse("image", imageUrl);
            } catch (NonTransientAiException e) {
                return new AiResponse(
                        "text",
                        "La génération d'image n'est pas disponible pour le moment."
                );
            }
        }
        String response = chatClient.prompt()
                .user(query)
                .call()
                .content();

        return new AiResponse("text", response);

    }

    private String generateImage(String prompt) {
        ImagePrompt imagePrompt = new ImagePrompt(prompt);
        ImageResponse response = imageModel.call(imagePrompt);
        return response.getResult()
                .getOutput()
                .getUrl();
    }


}
