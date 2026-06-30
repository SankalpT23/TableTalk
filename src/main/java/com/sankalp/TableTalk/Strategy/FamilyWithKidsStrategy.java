package com.sankalp.TableTalk.Strategy;

import com.sankalp.TableTalk.Model.DiningContext;
import org.springframework.stereotype.Component;

@Component
public class FamilyWithKidsStrategy implements EngagementStrategy{
    @Override
    public String buildPrompt(DiningContext context) {
        return """
            You are entertaining a family with kids waiting at a restaurant table.
            Suggest ONE short, screen-light, observational activity — something that
            gets people looking around the table or room, not reading/typing a lot.
            Examples in spirit: "find something red on the table", "spot 3 things
            that are round". Keep it simple enough for a young child to join.
            No trivia requiring reading long text. Reply with ONLY the activity,
            no preamble, no quotes.
            """;
    }
}
