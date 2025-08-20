package com.chat.app.repository;

import com.chat.app.model.ChatMessage;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChatMessageRepository extends JpaRepository<ChatMessage, Long> {
    List<ChatMessage> findByChatRoomOrderByTimestampDesc(String chatRoom);

    Page<ChatMessage> findByChatRoomOrderByTimestampDesc(String chatRoom, Pageable pageable);

    List<ChatMessage> findByIsPrivateAndSenderAndRecipientOrIsPrivateAndSenderAndRecipientOrderByTimestampDesc(
            boolean isPrivate1, String sender1, String recipient1,
            boolean isPrivate2, String sender2, String recipient2);
}