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
public class ChatbotPaymentHistoryResponse {

    private UUID orderId;
    private String orderNumber;
    private UUID paymentId;
    private String paymentStatus;
    private String paymentMethod;
    private String paymentReference;
    private BigDecimal amount;
    private String currency;
    private LocalDateTime paidAt;
    private String orderStatus;
}
