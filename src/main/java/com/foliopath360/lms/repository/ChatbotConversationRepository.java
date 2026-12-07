package com.foliopath360.lms.repository;

import com.foliopath360.lms.entity.ChatbotConversation;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ChatbotConversationRepository extends JpaRepository<ChatbotConversation, UUID> {

    Page<ChatbotConversation> findByUserIdOrderByLastMessageAtDesc(UUID userId, Pageable pageable);

    Page<ChatbotConversation> findBySessionIdAndUserIsNullOrderByLastMessageAtDesc(String sessionId, Pageable pageable);

    Optional<ChatbotConversation> findByIdAndUserId(UUID id, UUID userId);

    Optional<ChatbotConversation> findByIdAndSessionIdAndUserIsNull(UUID id, String sessionId);
}
