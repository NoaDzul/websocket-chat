package com.noa.springboot.backend.chat.springboot_backend_chat.controllers;

import com.noa.springboot.backend.chat.springboot_backend_chat.models.Message;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

import java.util.Date;

@Controller
public class ChatController {

    @MessageMapping("/message")
    @SendTo("/chat/message")
    public Message receiveMessage(Message message){
        message.setDate(new Date().getTime());
        message.setText("Recibido por el broker : " + message.getText());
        return message;
    }

}
