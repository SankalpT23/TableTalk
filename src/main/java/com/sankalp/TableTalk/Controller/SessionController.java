package com.sankalp.TableTalk.Controller;

import com.sankalp.TableTalk.DTO.ActivityDTO;
import com.sankalp.TableTalk.DTO.SessionRequest;
import com.sankalp.TableTalk.DTO.SessionResponse;
import com.sankalp.TableTalk.Model.ActivityType;
import com.sankalp.TableTalk.Model.DiningContext;
import com.sankalp.TableTalk.Model.PartyType;
import com.sankalp.TableTalk.Service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    @Autowired
    private SessionService sessionService;

    @PostMapping("/create")
    public ResponseEntity<SessionResponse> createSession(@RequestBody SessionRequest sessionRequest) {
        DiningContext context = DiningContext.builder()
                .partyType(sessionRequest.getPartyType())
                .groupSize(sessionRequest.getGroupSize())
                .build();
        UUID sessionId = sessionService.createSession(context);

        return new ResponseEntity<>(new SessionResponse(sessionId), HttpStatus.OK);
    }

    @GetMapping("/{id}/activity")
    public ResponseEntity<List<ActivityDTO>> getSessions(@PathVariable("id") UUID id) {
        DiningContext context = sessionService.getSession(id);
        ActivityDTO activity = stubActivityFor(context.getPartyType());
        return new ResponseEntity<>(List.of(activity), HttpStatus.OK);
    }

    private ActivityDTO stubActivityFor(PartyType partyType) {
        String content = switch (partyType) {
            case FAMILY_WITH_KIDS -> "Find something red on the table before the food arrives!";
            case COUPLE -> "What's a small thing that made you smile this week?";
            case FRIENDS -> "Would you rather: never eat pizza again, or never eat dessert again?";
        };

        return ActivityDTO.builder()
                .id(UUID.randomUUID().toString())
                .type(ActivityType.QUESTION)
                .content(content)
                .build();
    }

}
