package com.hhit.controller;

import com.hhit.domain.SMS;
import com.hhit.service.SMSCodeService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
//@RequestMapping("/sms")
public class SMSCodeController {
    @Resource
    private SMSCodeService service;

    @GetMapping("/{tel}")
    public String getCode(@PathVariable String tel) {
        return service.getCode(tel);
    }

    @PostMapping
    public boolean checkCode(SMS sms) {
        return service.checkCode(sms);
    }
}
