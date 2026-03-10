package com.example.Message.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class MessageHistory {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    @Column(nullable = false)
    private String senderEmail;
    @Column(nullable = false)
    private String receiverEmail;
    private  LocalDateTime time;
    private String message;

}
