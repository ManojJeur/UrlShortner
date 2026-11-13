package com.project.urlshortener.ai;

import com.project.urlshortener.constants.ErrorCodes;
import com.project.urlshortener.exception.ServiceUnavailableException;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.stereotype.Service;

@Service
@ConditionalOnProperty(prefix = "app.ai", name = "enabled", havingValue = "true")
public class SpringAiGateway implements AiGateway {

    private final ObjectProvider<ChatClient.Builder> chatClientBuilderProvider;

    public SpringAiGateway(ObjectProvider<ChatClient.Builder> chatClientBuilderProvider) {
        this.chatClientBuilderProvider = chatClientBuilderProvider;
    }

    @Override
    public <T> T generateStructured(String systemPrompt, String userPrompt, Class<T> responseType) {
        ChatClient.Builder chatClientBuilder;
        try {
            chatClientBuilder = chatClientBuilderProvider.getIfAvailable();
        } catch (RuntimeException exception) {
            throw new ServiceUnavailableException(
                    "AI service is not configured. Set SPRING_AI_MODEL_CHAT=openai and provide GROQ_API_KEY.",
                    ErrorCodes.SERVICE_UNAVAILABLE
            );
        }
        if (chatClientBuilder == null) {
            throw new ServiceUnavailableException(
                    "AI service is not configured. Set SPRING_AI_MODEL_CHAT=openai and provide GROQ_API_KEY.",
                    ErrorCodes.SERVICE_UNAVAILABLE
            );
        }

        try {
            return chatClientBuilder.build().prompt()
                    .system(systemPrompt)
                    .user(userPrompt)
                    .call()
                    .entity(responseType);
        } catch (RuntimeException exception) {
            throw new ServiceUnavailableException(
                    "AI service is temporarily unavailable",
                    ErrorCodes.SERVICE_UNAVAILABLE
            );
        }
    }
}
