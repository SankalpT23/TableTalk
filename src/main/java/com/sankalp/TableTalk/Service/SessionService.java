package com.sankalp.TableTalk.Service;

import com.sankalp.TableTalk.Model.DiningContext;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SessionService {

    private final Map<UUID, DiningContext> sessionMap = new ConcurrentHashMap<>();
    private final Map<UUID, Instant> lastActivityCall = new ConcurrentHashMap<>();
    private final Map<UUID, List<String>> feedbackLog = new ConcurrentHashMap<>();

    private static final Duration MIN_GAP = Duration.ofSeconds(2);

    public UUID createSession(DiningContext diningContext){
        UUID sessionId = UUID.randomUUID();
        sessionMap.put(sessionId, diningContext);
        return sessionId;
    }

    public DiningContext getSession(UUID sessionId){
        DiningContext diningContext = sessionMap.get(sessionId);
        if(diningContext == null){
            throw new RuntimeException("Session Not Found" + sessionId);
        }
        return diningContext;
    }

    public void checkThrottle(UUID sessionId) {
        Instant now = Instant.now();
        Instant last = lastActivityCall.get(sessionId);
        if (last != null && Duration.between(last, now).compareTo(MIN_GAP) < 0) {
            throw new IllegalStateException("Too many requests — slow down a bit");
        }
        lastActivityCall.put(sessionId, now);
    }
    public void recordFeedback(UUID sessionId, String activityId, boolean liked) {
        getSession(sessionId); // validates session exists, throws if not
        feedbackLog
                .computeIfAbsent(sessionId, k -> new java.util.ArrayList<>())
                .add(activityId + " -> " + (liked ? "LIKED" : "DISLIKED"));
    }
}
