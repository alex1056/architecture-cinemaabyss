package api.events.service;

import api.events.config.KafkaTopics;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumerService {

    @KafkaListener(
            topics = {
                    KafkaTopics.MOVIE_EVENTS,
                    KafkaTopics.USER_EVENTS,
                    KafkaTopics.PAYMENT_EVENTS
            },
            groupId = "cinema-group"
    )
    public void listen(Object event) {
        log.info("Received from Kafka: {}", event);
    }
}

