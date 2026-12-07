package com.foliopath360.lms.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatbotCourseSummaryResponse {

    private UUID id;
    private String courseCode;
    private String title;
    private String slug;
    private String shortDescription;
    private String level;
    private String language;
    private BigDecimal price;
    private String status;
    private LocalDateTime publishedAt;
    private Long enrollmentCount;
    private Integer moduleCount;
    private Integer lessonCount;
    private Integer estimatedMinutes;
}
