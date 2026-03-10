package com.example.Message.Rest;

import com.example.Message.Entity.MessageHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MessageRepo extends JpaRepository<MessageHistory,Long> {
    @Query("""
SELECT m FROM MessageHistory m
WHERE (m.senderEmail = :senderEmail AND m.receiverEmail = :receiverEmail)
   OR (m.senderEmail = :receiverEmail AND m.receiverEmail = :senderEmail)
ORDER BY m.id
""")
    List<MessageHistory> findByChat(String senderEmail, String receiverEmail);
}
