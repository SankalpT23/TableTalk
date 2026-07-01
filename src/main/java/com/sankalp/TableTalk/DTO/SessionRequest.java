package com.sankalp.TableTalk.DTO;

import com.sankalp.TableTalk.Model.DiningContext;
import com.sankalp.TableTalk.Model.PartyType;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SessionRequest {
    private String language;
    private PartyType partyType;
    private int groupSize;
}
