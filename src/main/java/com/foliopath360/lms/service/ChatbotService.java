package com.foliopath360.lms.service;

import com.foliopath360.lms.dto.request.ChatbotMessageRequest;
import com.foliopath360.lms.dto.request.SupportTicketRequest;
import com.foliopath360.lms.dto.response.*;
import com.foliopath360.lms.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface ChatbotService {

    ChatbotReplyResponse processMessage(ChatbotMessageRequest request, User user);

    Page<ChatbotConversationResponse> getConversations(User user, String sessionId, Pageable pageable);

    ChatbotConversationResponse getConversation(UUID conversationId, User user, String sessionId);

    List<ChatbotCourseSummaryResponse> getCourseCategories();

    List<ChatbotCourseSummaryResponse> getCourseCatalog(String query, String category, String level);

    ChatbotCourseDetailResponse getCourseDetails(UUID courseId);

    ChatbotEnrollmentAssistanceResponse getEnrollmentAssistance(UUID courseId, User user);

    ChatbotStudentContextResponse getStudentContext(User user);

    List<ChatbotPaymentHistoryResponse> getPaymentHistory(User user);

    Page<InvoiceResponse> getInvoices(User user, Pageable pageable);

    SupportTicketResponse createSupportTicket(SupportTicketRequest request, User user);

    Page<SupportTicketResponse> getSupportTickets(User user, Pageable pageable);
}
