package com.hhit.service.impl.rocketmq;

import com.hhit.service.MessageService;
import org.apache.rocketmq.client.producer.SendCallback;
import org.apache.rocketmq.client.producer.SendResult;
import org.apache.rocketmq.spring.core.RocketMQTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

//@Service
public class MessageServiceRocketmqImpl implements MessageService {
    @Resource
    private RocketMQTemplate rocketMQTemplate;

    @Override
    public void sendMessage(String id) {
        //普通生产消息
        rocketMQTemplate.convertAndSend("order_sm_id", id);
        //异步生产消息
//        SendCallback callback = new SendCallback() {
//            @Override
//            public void onSuccess(SendResult sendResult) {
//                System.out.println("发送消息成功。");
//            }
//
//            @Override
//            public void onException(Throwable throwable) {
//                System.out.println("发送消息失败");
//            }
//        };
        System.out.println("待发送的短信已经纳入处理队列(rocketmq):" + id);
//        rocketMQTemplate.asyncSend("order_sm_id", id, callback);


        //rocketMQTemplate.syncSend();
    }

    @Override
    public String doMessage() {
        return "";
    }
}
