package com.sankalp.TableTalk.Strategy;

import com.sankalp.TableTalk.Model.DiningContext;
import com.sankalp.TableTalk.Model.PartyType;

public interface EngagementStrategy {
    String buildPrompt(DiningContext context);
}
