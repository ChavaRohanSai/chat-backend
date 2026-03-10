package com.example.Message.Controller;

import com.example.Message.Dto.MessageDto;
import com.example.Message.Entity.MessageHistory;
import com.example.Message.Service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@CrossOrigin(origins = "*")

@RestController
public class MessageController {
    @Autowired
    private MessageService messageService;
    @PostMapping("/chatting")
    public void sendMessage(@RequestBody MessageDto messageDto){
        messageService.sendMessage(messageDto);
    }

    @GetMapping("/GetAllMessages")
    public List<MessageHistory> getAllMessages(
            @RequestParam String senderEmail,
            @RequestParam String receiverEmail){

        return messageService.getAllMessages(senderEmail, receiverEmail);
    }

}
