# Chatbot API Endpoints

Base path: `/api/chatbot`

## Public / Guest Endpoints

### 1. Process chatbot message
- **POST** `/api/chatbot/messages`
- **Auth**: Public (optional JWT). Authenticated users get account-aware responses.
- **Request**
```json
{
  "message": "Show me available courses and pricing",
  "conversationId": null,
  "sessionId": "guest-session-123"
}
```
- **Response**
```json
{
  "conversationId": "8b4d4b2a-5f2c-4ab9-9d95-8f26d7b3f111",
  "sessionId": "guest-session-123",
  "intent": "COURSE_CATALOG",
  "responseSource": "RULE_BASED",
  "userMessage": {
    "id": "uuid",
    "role": "USER",
    "content": "Show me available courses and pricing",
    "createdAt": "2026-12-03T10:00:00"
  },
  "assistantMessage": {
    "id": "uuid",
    "role": "ASSISTANT",
    "content": "Here are available published courses...",
    "intent": "COURSE_CATALOG",
    "responseSource": "RULE_BASED",
    "createdAt": "2026-12-03T10:00:01"
  },
  "suggestions": ["Show available courses", "How do I enroll in a course?"]
}
```

### 2. List conversations
- **GET** `/api/chatbot/conversations?sessionId=guest-session-123&page=0&size=20`
- **Auth**: JWT for student conversations, or `sessionId` for guest conversations.

### 3. Get conversation details
- **GET** `/api/chatbot/conversations/{conversationId}?sessionId=guest-session-123`
- **Auth**: JWT owner or matching guest `sessionId`.

### 4. Course categories/levels
- **GET** `/api/chatbot/courses/categories`

### 5. Course catalog
- **GET** `/api/chatbot/courses?query=java&category=BEGINNER&level=BEGINNER`
- Returns published courses with duration, pricing, and descriptions.

### 6. Course details
- **GET** `/api/chatbot/courses/{courseId}`

### 7. Enrollment assistance
- **GET** `/api/chatbot/enrollment-assistance?courseId={courseId}`
- Public for general guidance; authenticated student receives account-aware response.

## Authenticated Student Endpoints (`ROLE_STUDENT`)

### 8. Student chatbot context
- **GET** `/api/chatbot/student/context`
- Returns dashboard, enrollments, learning progress, payment history, invoices, support tickets, certification status.

### 9. Student dashboard
- **GET** `/api/chatbot/student/dashboard`

### 10. Student learning progress
- **GET** `/api/chatbot/student/progress`

### 11. Certification status
- **GET** `/api/chatbot/student/certification-status`
- **Response**
```json
{
  "message": "In progress: complete enrolled course requirements to become eligible for certification."
}
```

### 12. Payment history
- **GET** `/api/chatbot/student/payments`

### 13. Invoices
- **GET** `/api/chatbot/student/invoices?page=0&size=20`

### 14. Download invoice PDF
- **GET** `/api/chatbot/invoices/{invoiceId}/download`
- Returns `application/pdf` with secure ownership checks.

### 15. Create support ticket
- **POST** `/api/chatbot/support-tickets`
- **Request**
```json
{
  "subject": "Unable to access lesson video",
  "description": "Lesson video keeps buffering on module 2.",
  "category": "TECHNICAL",
  "priority": "HIGH",
  "contactEmail": "student@example.com"
}
```

### 16. List support tickets
- **GET** `/api/chatbot/support-tickets?page=0&size=20`

## Security Notes
- AI provider keys are configured server-side via environment variables: `CHATBOT_AI_API_KEY`, `CHATBOT_AI_ENABLED`, `CHATBOT_AI_MODEL`, `CHATBOT_AI_BASE_URL`.
- Student endpoints require JWT with `ROLE_STUDENT`.
- Guest conversation access requires matching `sessionId`.
- Invoice download reuses existing invoice authorization checks.
