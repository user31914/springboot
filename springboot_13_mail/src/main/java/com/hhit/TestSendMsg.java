package com.hhit;

import com.hhit.service.SendMailService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;

@Component
public class TestSendMsg {
    @Resource
    private SendMailService service;
    @Scheduled(cron = "0/10 * * * * ?")
    public void sendMsg(){
        service.sendMsg();
    }
}
