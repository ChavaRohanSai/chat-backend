package com.example.Message.Dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MessageDto {
    private String senderEmail;
    private String receiverEmail;
    private String message;
}
