package com.hhit.controller;

import com.hhit.service.MessageService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/msgs")
public class MessageController {
    @Resource
    private MessageService service;

    @GetMapping
    public String doMessage(){
       return service.doMessage();
    }
}
