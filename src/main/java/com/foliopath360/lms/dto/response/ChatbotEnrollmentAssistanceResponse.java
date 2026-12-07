package com.foliopath360.lms.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatbotEnrollmentAssistanceResponse {

    private String message;
    private List<ChatbotCourseSummaryResponse> recommendedCourses;
    private List<String> nextSteps;
}
