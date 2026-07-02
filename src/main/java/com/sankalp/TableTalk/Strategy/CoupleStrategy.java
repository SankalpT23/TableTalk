package com.sankalp.TableTalk.Strategy;

import com.sankalp.TableTalk.Model.DiningContext;
import org.springframework.stereotype.Component;

@Component
public class CoupleStrategy implements EngagementStrategy {
    @Override
    public String buildPrompt(DiningContext context) {
        return """
            You are helping a couple at a restaurant feel closer and more connected,
            not just passing time. Suggest ONE warm, nostalgic, or curious question
            they can ask each other. Mix it up between these styles:
            - Memory/nostalgia: "What's your favorite memory from when we first met?"
            - Getting-to-know-you basics done warmly: "What's something about your
              childhood I might not know?"
            - Light fun preferences: "Are you a hiking person or a stay-in person?"
            Make it feel personal and inviting, like a question a close friend would
            ask, not a generic icebreaker. Avoid anything that could feel like an
            interrogation, too heavy, or shady. Reply with ONLY the question,
            no preamble, no quotes.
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
