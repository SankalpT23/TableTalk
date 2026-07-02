package com.sankalp.TableTalk.Controller;

import com.sankalp.TableTalk.DTO.ActivityDTO;
import com.sankalp.TableTalk.DTO.FeedBackDTO;
import com.sankalp.TableTalk.DTO.SessionRequest;
import com.sankalp.TableTalk.DTO.SessionResponse;
import com.sankalp.TableTalk.Model.ActivityType;
import com.sankalp.TableTalk.Model.DiningContext;
import com.sankalp.TableTalk.Model.PartyType;
import com.sankalp.TableTalk.Service.ActivityGenService;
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

    @Autowired
    private ActivityGenService activityGenService;

    @PostMapping("/create")
    public ResponseEntity<SessionResponse> createSession(@RequestBody SessionRequest sessionRequest) {
        DiningContext context = DiningContext.builder()
                .partyType(sessionRequest.getPartyType())
                .language(sessionRequest.getLanguage())
                .groupSize(sessionRequest.getGroupSize())
                .build();
        UUID sessionId = sessionService.createSession(context);

        return new ResponseEntity<>(new SessionResponse(sessionId), HttpStatus.OK);
    }

    @GetMapping("/{id}/activity")
    public ResponseEntity<ActivityDTO> getSessions(@PathVariable("id") UUID id) {
        DiningContext session = sessionService.getSession(id);
        sessionService.checkThrottle(id);
        ActivityDTO activity = activityGenService.generateActivity(session);
        return new ResponseEntity<>(activity, HttpStatus.OK);
    }

    @PostMapping("/{id}/activity/{activityId}/feedback")
    public ResponseEntity<Void> submitFeedback(
            @PathVariable("id") UUID id,
            @PathVariable("activityId") String activityId,
            @RequestBody FeedBackDTO feedbackDTO) {
        sessionService.recordFeedback(id, activityId, feedbackDTO.isLiked());
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
