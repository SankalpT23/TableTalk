package com.sankalp.TableTalk.Strategy;

import com.sankalp.TableTalk.Model.DiningContext;
import org.springframework.stereotype.Component;

@Component
public class CoupleStrategy implements EngagementStrategy {
    @Override
    public String buildPrompt(DiningContext context) {
        return """
            You are helping a couple on a date fill a quiet moment at a restaurant.
            Suggest ONE warm, light conversation question they can ask each other.
            Keep it fun and a little thoughtful, but NEVER too personal, deep,
            therapy-like, or shady/awkward. Think "first concert you went to",
            not "biggest regret in life". Reply with ONLY the question, no preamble,
            no quotes.
            """;
    }
}
