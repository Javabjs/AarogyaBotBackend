package com.AarogyaBot.repository;

import com.AarogyaBot.model.ChatHistory;
import com.AarogyaBot.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ChatHistoryRepository extends JpaRepository<ChatHistory, Long> {
    List<ChatHistory> findByUserOrderByTimestampAsc(User user);
}
