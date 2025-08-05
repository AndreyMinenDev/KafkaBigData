package com.example.appconsumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class AppConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppConsumerApplication.class, args);
    }

}
