package com.hhit.service.impl;

import com.hhit.service.MessageService;
import com.hhit.service.OrderService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class OrderServiceImpl implements OrderService {
    @Resource
    private MessageService service;
    @Override
    public void order(String id) {
        //一系列的操作
        System.out.println("订单开始处理");
        service.sendMessage(id);
        System.out.println("订单处理结束");
        System.out.println();
    }
}
