package com.sankalp.TableTalk.DTO;

import lombok.*;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SessionResponse {

    private UUID sessionId;
}
