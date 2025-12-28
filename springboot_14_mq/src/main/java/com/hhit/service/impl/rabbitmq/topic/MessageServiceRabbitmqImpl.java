package com.hhit.service.impl.rabbitmq.topic;

import com.hhit.service.MessageService;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

//@Service
public class MessageServiceRabbitmqImpl implements MessageService {
    @Resource
    private AmqpTemplate amqpTemplate;

    @Override
    public void sendMessage(String id) {
        amqpTemplate.convertAndSend("topic_exchange","topic.orders.binding",id);
        System.out.println("待发送短信的订单已经纳入(rabbitmq)处理队列,id"+id);
    }

    @Override
    public String doMessage() {
        return "";
    }
}
