package com.sankalp.TableTalk.Service;

import com.sankalp.TableTalk.DTO.ActivityDTO;
import com.sankalp.TableTalk.Model.ActivityType;
import com.sankalp.TableTalk.Model.DiningContext;
import com.sankalp.TableTalk.Strategy.CoupleStrategy;
import com.sankalp.TableTalk.Strategy.EngagementStrategy;
import com.sankalp.TableTalk.Strategy.FamilyWithKidsStrategy;
import com.sankalp.TableTalk.Strategy.FriendsStrategy;
import lombok.Builder;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ActivityGenService {

    private final ChatClient chatClient;

    public ActivityGenService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @Autowired
    private FamilyWithKidsStrategy familyWithKidsStrategy;
    @Autowired
    private CoupleStrategy coupleStrategy;
    @Autowired
    private FriendsStrategy friendsStrategy;

    public ActivityDTO generateActivity(DiningContext context) {
        EngagementStrategy strategy = switch (context.getPartyType()) {
            case FAMILY_WITH_KIDS -> familyWithKidsStrategy;
            case COUPLE -> coupleStrategy;
            case FRIENDS -> friendsStrategy;
        };

        String prompt = strategy.buildPrompt(context);

        String content = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        return ActivityDTO.builder()
                .id(UUID.randomUUID().toString())
                .type(ActivityType.QUESTION)
                .content(content)
                .build();
    }
}
