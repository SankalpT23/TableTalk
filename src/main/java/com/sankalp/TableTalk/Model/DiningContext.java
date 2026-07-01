package com.sankalp.TableTalk.Model;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DiningContext {
    private String language;
    private PartyType partyType;
    private int groupSize;
}
