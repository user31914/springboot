package com.hhit.service.impl.kafka.listener;

import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
public class MyKafkaListener {
    @KafkaListener(topics = "ithh2026")
    public void onMessage(ConsumerRecord<?, ?> record) {
        System.out.println("已完成短信业务，id:" + record.value());
    }
}
