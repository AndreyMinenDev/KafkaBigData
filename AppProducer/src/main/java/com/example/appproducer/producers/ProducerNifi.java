package com.example.appproducer.producers;

import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class ProducerNifi {

    private final String topic;

    private final KafkaTemplate<String, String> template;

    public ProducerNifi(KafkaTemplate<String, String> template,
                        @Value("${kafka.topic}") String topic) {
        this.template = template;
        this.topic = topic;
    }

    @PostConstruct
    @Scheduled(fixedRateString = "${kafka.produce_timeout}")
    public void startProducer(){
        final String payload = String.format("New UUID for You: %s", UUID.randomUUID());
        log.info("Send to {} payload: {}", topic, payload);
        template.send(topic, payload);
    }

}
