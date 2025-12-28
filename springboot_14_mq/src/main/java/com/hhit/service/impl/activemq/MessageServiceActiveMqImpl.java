package com.hhit.service.impl.activemq;

import com.hhit.service.MessageService;
import org.springframework.jms.core.JmsMessagingTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

//@Service
public class MessageServiceActiveMqImpl implements MessageService {

    @Resource
    private JmsMessagingTemplate messagingTemplate;
    @Override
    public void sendMessage(String id) {
        messagingTemplate.convertAndSend("hua",id);
        System.out.println("待发送短信的订单已经纳入处理队列,id"+id);
    }

    @Override
    public String doMessage() {
        String id = messagingTemplate.receiveAndConvert("hua",String.class);
        System.out.println("已完成短信业务发送,id"+id);
        return id;
    }
}
