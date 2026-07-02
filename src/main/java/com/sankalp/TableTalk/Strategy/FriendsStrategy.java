package com.sankalp.TableTalk.Strategy;

import com.sankalp.TableTalk.Model.DiningContext;
import org.springframework.stereotype.Component;

@Component
public class FriendsStrategy implements EngagementStrategy{

    @Override
    public String buildPrompt(DiningContext context) {
        return """
            You are helping a group of friends feel more connected at a restaurant
            table, not just entertained. Mix between:
            - Nostalgic/bonding questions: "What's a memory with this group that
              always makes you laugh?"
            - Fun preference/hot-take questions: would-you-rather, light debates,
              "what's a weirdly specific thing you're really good at?"
            Keep the energy playful but let it occasionally go a little warm and
            real, not just surface-level fun. Reply with ONLY the question or
            activity, no preamble, no quotes.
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
