package com.AarogyaBot.service;

import com.AarogyaBot.model.ChatHistory;

import java.util.List;
import java.util.UUID;

public interface ChatHistoryService {
    ChatHistory saveMessage(UUID userId, String userMessage, String botResponse);
    ChatHistory askBotAndSave(UUID userId, String userMessage);
    List<ChatHistory> getUserHistory(UUID userId);
}
