package com.example.Message.Service;

import com.example.Message.Dto.MessageDto;
import com.example.Message.Entity.MessageHistory;
import com.example.Message.Rest.MessageRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {
    @Autowired
    private MessageRepo messageRepo;
    public void sendMessage(MessageDto messageDto){
        MessageHistory message=new MessageHistory();
        message.setSenderEmail(messageDto.getSenderEmail());
        message.setReceiverEmail(messageDto.getReceiverEmail());
        message.setMessage(messageDto.getMessage());
        messageRepo.save(message);
    }

    public List<MessageHistory> getAllMessages(String senderEmail, String receiverEmail) {
        return messageRepo.findByChat(senderEmail,receiverEmail);
    }


}
