package com.example.demo.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Message;
import com.example.demo.repository.MessageRepository;

@Service
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final MessageRepository repository;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate,
                                MessageRepository repository) {

        this.kafkaTemplate = kafkaTemplate;
        this.repository = repository;
    }

    public void sendMessage(String message) {

        kafkaTemplate.send("orders", message);

        repository.save(new Message(message));

        System.out.println("Producer Sent : " + message);

    }
}