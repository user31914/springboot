package com.hhit.service.impl.kafka;

import com.hhit.service.MessageService;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class MessageServiceKafkaImpl implements MessageService {

    @Resource
    private KafkaTemplate<String, String> kafkaTemplate;

    @Override
    public void sendMessage(String id) {
        kafkaTemplate.send("ithh2026",id);
        System.out.println("使用Kafka将待发送短信的订单纳入处理队列，id:" + id);
    }

    @Override
    public String doMessage() {
        return "";
    }
}
