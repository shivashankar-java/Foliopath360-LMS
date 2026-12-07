package com.foliopath360.lms.controller;

import com.foliopath360.lms.dto.request.ChatbotMessageRequest;
import com.foliopath360.lms.dto.request.SupportTicketRequest;
import com.foliopath360.lms.dto.response.*;
import com.foliopath360.lms.entity.User;
import com.foliopath360.lms.service.ChatbotService;
import com.foliopath360.lms.service.InvoiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/chatbot")
@RequiredArgsConstructor
@Tag(name = "Chatbot", description = "Foliopath 360 AI Chatbot APIs")
public class ChatbotController {

    private final ChatbotService chatbotService;
    private final InvoiceService invoiceService;

    @PostMapping("/messages")
    @Operation(
            summary = "Process a chatbot message",
            description = "Handles guest and authenticated chatbot messages, stores conversation history, and returns an AI/rule-based response.",
            responses = @ApiResponse(responseCode = "200", description = "Message processed",
                    content = @Content(schema = @Schema(implementation = ChatbotReplyResponse.class),
                            examples = @ExampleObject(value = "{\"conversationId\":\"8b4d4b2a-5f2c-4ab9-9d95-8f26d7b3f111\",\"sessionId\":\"guest-session-123\",\"intent\":\"COURSE_CATALOG\",\"responseSource\":\"RULE_BASED\",\"assistantMessage\":{\"role\":\"ASSISTANT\",\"content\":\"Here are available published courses...\"}}")))
    )
    public ResponseEntity<ChatbotReplyResponse> processMessage(
            @Valid @RequestBody ChatbotMessageRequest request,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(chatbotService.processMessage(request, user));
    }

    @GetMapping("/conversations")
    @Operation(summary = "List chatbot conversations", description = "Authenticated users get their conversations. Guests must pass sessionId.")
    public ResponseEntity<Page<ChatbotConversationResponse>> getConversations(
            @AuthenticationPrincipal User user,
            @RequestParam(required = false) String sessionId,
            @ParameterObject @PageableDefault(size = 20, sort = "lastMessageAt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(chatbotService.getConversations(user, sessionId, pageable));
    }

    @GetMapping("/conversations/{conversationId}")
    @Operation(summary = "Get chatbot conversation details")
    public ResponseEntity<ChatbotConversationResponse> getConversation(
            @PathVariable UUID conversationId,
            @AuthenticationPrincipal User user,
            @RequestParam(required = false) String sessionId
    ) {
        return ResponseEntity.ok(chatbotService.getConversation(conversationId, user, sessionId));
    }

    @GetMapping("/courses/categories")
    @Operation(summary = "Get course categories/levels for chatbot")
    public ResponseEntity<List<ChatbotCourseSummaryResponse>> getCategories() {
        return ResponseEntity.ok(chatbotService.getCourseCategories());
    }

    @GetMapping("/courses")
    @Operation(summary = "Get published course catalog for chatbot")
    public ResponseEntity<List<ChatbotCourseSummaryResponse>> getCourses(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String level
    ) {
        return ResponseEntity.ok(chatbotService.getCourseCatalog(query, category, level));
    }

    @GetMapping("/courses/{courseId}")
    @Operation(summary = "Get published course details for chatbot")
    public ResponseEntity<ChatbotCourseDetailResponse> getCourseDetails(@PathVariable UUID courseId) {
        return ResponseEntity.ok(chatbotService.getCourseDetails(courseId));
    }

    @GetMapping("/enrollment-assistance")
    @Operation(summary = "Get enrollment assistance", description = "Returns enrollment guidance. Authenticated students get account-aware guidance.")
    public ResponseEntity<ChatbotEnrollmentAssistanceResponse> getEnrollmentAssistance(
            @RequestParam(required = false) UUID courseId,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.ok(chatbotService.getEnrollmentAssistance(courseId, user));
    }

    @GetMapping("/student/context")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Get authenticated student chatbot context")
    public ResponseEntity<ChatbotStudentContextResponse> getStudentContext(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(chatbotService.getStudentContext(user));
    }

    @GetMapping("/student/dashboard")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Get student dashboard info for chatbot")
    public ResponseEntity<StudentDashboardResponse> getStudentDashboard(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(chatbotService.getStudentContext(user).getDashboard());
    }

    @GetMapping("/student/progress")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Get student learning progress for chatbot")
    public ResponseEntity<List<ModuleProgressResponse>> getStudentProgress(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(chatbotService.getStudentContext(user).getLearningProgress());
    }

    @GetMapping("/student/certification-status")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Get student certification eligibility/status")
    public ResponseEntity<MessageResponse> getCertificationStatus(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(MessageResponse.builder()
                .message(chatbotService.getStudentContext(user).getCertificationStatus())
                .build());
    }

    @GetMapping("/student/payments")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Get student payment history for chatbot")
    public ResponseEntity<List<ChatbotPaymentHistoryResponse>> getPayments(@AuthenticationPrincipal User user) {
        return ResponseEntity.ok(chatbotService.getPaymentHistory(user));
    }

    @GetMapping("/student/invoices")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Get student invoices for chatbot")
    public ResponseEntity<Page<InvoiceResponse>> getInvoices(
            @AuthenticationPrincipal User user,
            @ParameterObject @PageableDefault(size = 20, sort = "invoiceDate", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(chatbotService.getInvoices(user, pageable));
    }

    @GetMapping("/invoices/{invoiceId}/download")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Download student invoice PDF through chatbot module")
    public ResponseEntity<byte[]> downloadInvoice(@PathVariable UUID invoiceId, @AuthenticationPrincipal User user) {
        InvoiceResponse invoice = invoiceService.getInvoice(invoiceId, user);
        byte[] pdf = invoiceService.download(invoiceId, user);
        String filename = URLEncoder.encode(invoice.getInvoiceNumber() + ".pdf", StandardCharsets.UTF_8).replace("+", " ");
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + filename + "\"")
                .header(HttpHeaders.CACHE_CONTROL, "no-store, private")
                .contentLength(pdf.length)
                .body(pdf);
    }

    @PostMapping("/support-tickets")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Create technical support ticket")
    public ResponseEntity<SupportTicketResponse> createSupportTicket(
            @Valid @RequestBody SupportTicketRequest request,
            @AuthenticationPrincipal User user
    ) {
        return ResponseEntity.status(HttpStatus.CREATED).body(chatbotService.createSupportTicket(request, user));
    }

    @GetMapping("/support-tickets")
    @PreAuthorize("hasRole('STUDENT')")
    @Operation(summary = "Get student support tickets")
    public ResponseEntity<Page<SupportTicketResponse>> getSupportTickets(
            @AuthenticationPrincipal User user,
            @ParameterObject @PageableDefault(size = 20, sort = "createdDt", direction = Sort.Direction.DESC) Pageable pageable
    ) {
        return ResponseEntity.ok(chatbotService.getSupportTickets(user, pageable));
    }
}
