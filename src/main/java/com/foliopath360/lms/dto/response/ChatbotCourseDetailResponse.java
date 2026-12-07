package com.foliopath360.lms.dto.response;

import lombok.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatbotCourseDetailResponse {

    private UUID id;
    private String courseCode;
    private String title;
    private String slug;
    private String shortDescription;
    private String description;
    private String thumbnailUrl;
    private String level;
    private String language;
    private BigDecimal price;
    private String status;
    private Integer moduleCount;
    private Integer lessonCount;
    private Integer estimatedMinutes;
    private List<ModuleResponse> modules;
}
