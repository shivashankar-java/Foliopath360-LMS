package com.foliopath360.lms.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "chatbot.ai")
public class ChatbotAiProperties {

    private boolean enabled = false;
    private String provider = "openai";
    private String apiKey = "";
    private String model = "gpt-4o-mini";
    private String baseUrl = "https://api.openai.com/v1";
    private int timeoutSeconds = 20;
    private double temperature = 0.2;
    private int maxTokens = 500;
}
