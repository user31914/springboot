package com.hhit.service.impl.rocketmq.listener;

import org.apache.rocketmq.spring.annotation.RocketMQMessageListener;
import org.apache.rocketmq.spring.core.RocketMQListener;
import org.springframework.stereotype.Component;

//@Component
//@RocketMQMessageListener(topic = "order_sm_id", consumerGroup = "group_rocketmq")
public class RocketmqListener implements RocketMQListener<String> {

    @Override
    public void onMessage(String id) {
        System.out.printf("已完成短信发送业务:id=" + id);
    }
}
