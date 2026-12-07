package com.foliopath360.lms.dto.response;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatbotReplyResponse {

    private UUID conversationId;
    private String sessionId;
    private String intent;
    private String responseSource;
    private ChatbotMessageResponse userMessage;
    private ChatbotMessageResponse assistantMessage;
    private List<String> suggestions;
}
