package com.hhit.controller;

import com.hhit.service.MsgService;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
//@RequestMapping("/msg")
public class MsgController {
    @Resource
    private MsgService service;

    @GetMapping("/{tele}")
    public String getById(@PathVariable String tele) {
        return service.getCode(tele);
    }

    @PostMapping
    public boolean checkCode(String tele, String code) {
        return service.checkCode(tele, code);
    }
}
