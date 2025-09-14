
package com.AarogyaBot.dto;

import java.util.UUID;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChatRequest {
private UUID userId;
private String userMessage;
}




