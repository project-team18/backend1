package com.example.careflow.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.careflow.models.ChatMessage;
import com.example.careflow.service.ChatService;

@RestController
@CrossOrigin(origins = "http://localhost:5500")
@RequestMapping("/api/chat")
public class ChatController {
	 @Autowired
	    private ChatService service;
	    @PostMapping("/send")
	    public ChatMessage sendMessage(
	            @RequestBody ChatMessage message){
	        return service.saveChat(message);
	    }
	    @GetMapping("/messages")
	    public List<ChatMessage> getAllMessages(){
	        return service.getAllChats();

	    }


}
