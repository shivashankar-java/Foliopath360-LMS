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
public class SupportTicketResponse {

    private UUID id;
    private String ticketNumber;
    private String subject;
    private String description;
    private String category;
    private String priority;
    private String status;
    private String contactEmail;
    private LocalDateTime createdAt;
    private LocalDateTime resolvedAt;
}
