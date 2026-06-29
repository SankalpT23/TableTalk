package com.sankalp.TableTalk.Service;

import com.sankalp.TableTalk.Model.DiningContext;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SessionService {

    private final Map<UUID, DiningContext> sessionMap = new ConcurrentHashMap<>();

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
}
