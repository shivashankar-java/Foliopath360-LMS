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
public class ChatbotConversationResponse {

    private UUID id;
    private String title;
    private String status;
    private String sessionId;
    private LocalDateTime createdAt;
    private LocalDateTime lastMessageAt;
    private List<ChatbotMessageResponse> messages;
}
