package com.AarogyaBot.service;

import com.AarogyaBot.model.ChatHistory;
import com.AarogyaBot.model.User;
import com.AarogyaBot.repository.ChatHistoryRepository;
import com.AarogyaBot.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.util.*;

@Service
public class ChatHistoryServiceImpl implements ChatHistoryService {

    private final ChatHistoryRepository chatHistoryRepository;
    private final UserRepository userRepository;
    private final RestTemplate restTemplate;

    private static final String ML_API_URL = "http://localhost:8000/chat";

    public ChatHistoryServiceImpl(ChatHistoryRepository chatHistoryRepository,
                                  UserRepository userRepository) {
        this.chatHistoryRepository = chatHistoryRepository;
        this.userRepository = userRepository;
        this.restTemplate = new RestTemplate();
    }

    @Override
    public ChatHistory saveMessage(UUID userId, String userMessage, String botResponse) {
        // 🔹 1. Ensure user exists
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("❌ User not found with ID: " + userId));

        // 🔹 2. If botResponse is not provided, call ML API
        if (botResponse == null || botResponse.isBlank()) {
            try {
                Map<String, String> request = Map.of("text", userMessage);

                Map response = restTemplate.postForObject(ML_API_URL, request, Map.class);
                System.out.println("🤖 ML API raw response: " + response);

                if (response != null && response.containsKey("reply")) {
                    Object replyObj = response.get("reply");
                    if (replyObj instanceof Map) {
                        Map replyMap = (Map) replyObj;
                        botResponse = replyMap.getOrDefault("answer", "⚠️ No answer found").toString();
                    }
                }

                if (botResponse == null || botResponse.isBlank()) {
                    botResponse = "⚠️ No response from AI.";
                }

            } catch (Exception e) {
                System.err.println("❌ Error calling ML API: " + e.getMessage());
                botResponse = "⚠️ ML API unreachable.";
            }
        }

        // 🔹 3. Save chat history
        ChatHistory history = new ChatHistory();
        history.setUser(user);
        history.setUserMessage(userMessage);
        history.setBotResponse(botResponse);
        history.setTimestamp(LocalDateTime.now());

        ChatHistory saved = chatHistoryRepository.save(history);
        System.out.println("✅ Saved chat: " + saved.getId() +
                " | UserMessage: " + saved.getUserMessage() +
                " | BotResponse: " + saved.getBotResponse());

        return saved;
    }

    @Override
    public ChatHistory askBotAndSave(UUID userId, String userMessage) {
        return saveMessage(userId, userMessage, null);
    }

    @Override
    public List<ChatHistory> getUserHistory(UUID userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("❌ User not found with ID: " + userId));

        return chatHistoryRepository.findByUserOrderByTimestampAsc(user);
    }
}
