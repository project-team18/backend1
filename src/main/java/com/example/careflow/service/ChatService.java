package com.example.careflow.service;

import java.util.List;

import com.example.careflow.models.ChatMessage;

public interface ChatService {
	ChatMessage saveChat(ChatMessage chatMessage);

    List<ChatMessage> getAllChats();
	 
}
