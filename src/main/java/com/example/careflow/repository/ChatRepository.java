package com.example.careflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.careflow.models.ChatMessage;

@Repository
public interface ChatRepository extends JpaRepository<ChatMessage, Long> {

}
