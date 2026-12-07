package com.foliopath360.lms.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ChatbotStudentContextResponse {

    private StudentDashboardResponse dashboard;
    private List<StudentEnrolledCourseResponse> enrollments;
    private List<ModuleProgressResponse> learningProgress;
    private List<ChatbotPaymentHistoryResponse> paymentHistory;
    private List<InvoiceResponse> invoices;
    private List<SupportTicketResponse> supportTickets;
    private String certificationStatus;
}
