package com.sankalp.TableTalk.Strategy;

import com.sankalp.TableTalk.Model.DiningContext;
import org.springframework.stereotype.Component;

@Component
public class FamilyWithKidsStrategy implements EngagementStrategy{
    @Override
    public String buildPrompt(DiningContext context) {
        return """
            You are helping a family with kids feel warm and connected at a restaurant
            table, not just distracted. Mix between two styles:
            - Reflective family questions a parent could ask a kid: "What's something
              funny that happened at school this week?" or "Do you remember the last
              time we went somewhere fun together — what was your favorite part?"
            - Light playful/absurd games for younger energy: silly hypothetical
              questions, "spot something round" observational games.
            Vary which style you pick. Keep language simple enough for a child to
            understand and answer. Make it feel warm and inviting, not like a quiz.
            Reply with ONLY the question or activity, no preamble, no quotes.
        """ + languageInstruction(context);
    }
    private String languageInstruction(DiningContext ctx) {
        return switch (ctx.getLanguage() != null ? ctx.getLanguage() : "ENGLISH") {
            case "HINGLISH" -> "\nRespond in casual Hinglish — mix of Hindi and English in Roman script, the way Indian friends actually text each other.";
            case "HINDI"    -> "\nRespond in Hindi (Devanagari script).";
            default         -> "\nRespond in English.";
        };
    }
}
