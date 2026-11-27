package api.events.controller;

import api.events.dto.EventResponse;
import api.events.dto.MovieEventRequest;
import api.events.dto.PaymentEventRequest;
import api.events.dto.UserEventRequest;
import api.events.service.KafkaProducerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
public class EventsController {
    private final KafkaProducerService kafkaProducerService;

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
}

