package api.events.controller;

import api.events.dto.EventResponse;
import api.events.dto.MovieEventRequest;
import api.events.dto.PaymentEventRequest;
import api.events.dto.UserEventRequest;
import api.events.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.health.actuate.endpoint.HealthEndpoint;
import org.springframework.boot.health.contributor.Status;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventsController {
    private final KafkaProducerService kafkaProducerService;
    private final HealthEndpoint healthEndpoint;

    @PostMapping("/movie")
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse createMovieEvent(@RequestBody MovieEventRequest request) {
        kafkaProducerService.sendEvent(request);
        return EventResponse.success();
    }

    @PostMapping("/user")
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse createUserEvent(@RequestBody UserEventRequest request) {
        kafkaProducerService.sendEvent(request);
        return EventResponse.success();
    }

    @PostMapping("/payment")
    @ResponseStatus(HttpStatus.CREATED)
    public EventResponse createPaymentEvent(@RequestBody PaymentEventRequest request) {
        kafkaProducerService.sendEvent(request);
        return EventResponse.success();
    }


    @GetMapping("/api/events/health")
    public ResponseEntity<Map<String, Boolean>> health() {
        Status status = healthEndpoint.health().getStatus();
        boolean isUp = Status.UP.equals(status);

        if (isUp) {
            return ResponseEntity.ok(Map.of("status", true));
        }
        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                .body(Map.of("status", false));
    }
}

