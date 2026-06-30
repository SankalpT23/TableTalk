package com.sankalp.TableTalk.Strategy;

import com.sankalp.TableTalk.Model.DiningContext;
import org.springframework.stereotype.Component;

@Component
public class FriendsStrategy implements EngagementStrategy{

    @Override
    public String buildPrompt(DiningContext context) {
        return """
            You are entertaining a group of friends waiting at a restaurant table.
            Suggest ONE fast-paced, fun activity or question — would-you-rather,
            quick hot-takes, or light trivia. Keep the energy playful and
            competitive, appropriate for any audience. Reply with ONLY the
            activity or question, no preamble, no quotes.
            """;
    }
}
