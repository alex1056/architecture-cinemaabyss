package api.events.service;

import api.events.config.KafkaTopics;
import api.events.dto.MovieEventRequest;
import api.events.dto.PaymentEventRequest;
import api.events.dto.UserEventRequest;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaProducerService {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(MovieEventRequest event) {
        sendEvent(KafkaTopics.MOVIE_EVENTS, event);
    }

    public void sendEvent(UserEventRequest event) {
        sendEvent(KafkaTopics.USER_EVENTS, event);
    }

    public void sendEvent(PaymentEventRequest event) {
        sendEvent(KafkaTopics.PAYMENT_EVENTS, event);
    }

    private void sendEvent(String topic, Object event) {
        kafkaTemplate.send(topic, event);
        log.info("Sent to [{}]: {}", topic, event);
    }
}


