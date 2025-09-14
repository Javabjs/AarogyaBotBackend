package com.AarogyaBot.controller;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.*;

import com.AarogyaBot.dto.ChatRequest;
import com.AarogyaBot.model.ChatHistory;
import com.AarogyaBot.service.ChatHistoryService;

@RestController
@RequestMapping("/chat")
@CrossOrigin(origins = "*")
public class ChatHistoryController {

    private final ChatHistoryService chatHistoryService;

    public ChatHistoryController(ChatHistoryService chatHistoryService) {
        this.chatHistoryService = chatHistoryService;
    }

    // 🔹 New endpoint: Ask bot and save automatically
    @PostMapping("/ask")
    public ChatHistory askBot(@RequestBody ChatRequest chatRequest) {
        return chatHistoryService.askBotAndSave(
                chatRequest.getUserId(),
                chatRequest.getUserMessage()
        );
    }

    // Old endpoint (manual save)
    @PostMapping("/save")
    public ChatHistory saveMessage(@RequestBody ChatRequest chatRequest) {
        return chatHistoryService.saveMessage(
                chatRequest.getUserId(),
                chatRequest.getUserMessage(),
                null // Bot response fetched in service
        );
    }

    @GetMapping("/history/{userId}")
    public List<ChatHistory> getHistory(@PathVariable UUID userId) {
        return chatHistoryService.getUserHistory(userId);
    }
}
