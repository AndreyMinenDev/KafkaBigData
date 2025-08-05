package com.example.appconsumer.consumers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ConsumerNifi {

    @KafkaListener(topics = "${kafka.topic}")
    public void consume(String text) {
        log.info("Payload: {}", text);
    }

}
