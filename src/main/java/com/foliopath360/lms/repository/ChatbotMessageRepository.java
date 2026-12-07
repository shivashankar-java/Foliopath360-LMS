package com.foliopath360.lms.repository;

import com.foliopath360.lms.entity.ChatbotMessage;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ChatbotMessageRepository extends JpaRepository<ChatbotMessage, UUID> {

    List<ChatbotMessage> findByConversationIdOrderByCreatedDtAsc(UUID conversationId, Pageable pageable);

    List<ChatbotMessage> findByConversationIdOrderByCreatedDtAsc(UUID conversationId);
}
