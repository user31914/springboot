package com.hhit.service.impl.rabbitmq.topic.listener;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

//@Component
public class TopicListener2 {
    @RabbitListener(queues = "topic_queue2")
    public void receive(String id){
        System.out.println("已完成短信发送业务(rabbitmq topic 2222)"+id);
    }
}
