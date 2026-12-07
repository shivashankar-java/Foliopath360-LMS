package com.foliopath360.lms.dto.response;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatbotMessageResponse {

    private UUID id;
    private String role;
    private String content;
    private String intent;
    private String responseSource;
    private LocalDateTime createdAt;
}
