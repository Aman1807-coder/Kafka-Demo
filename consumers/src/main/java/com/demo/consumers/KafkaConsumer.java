package com.demo.consumers;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RestController;

@Component
public class KafkaConsumer {

    @KafkaListener(topics = "my-topics", groupId = "my-new-group-1")
    public void listen1(String message) {
        System.out.println("Received Message 1 : " + message);
    }

    @KafkaListener(topics = "my-topics", groupId = "my-new-group-2")
    public void listen2(String message) {
        System.out.println("Received Message 2 : " + message);
    }
}
