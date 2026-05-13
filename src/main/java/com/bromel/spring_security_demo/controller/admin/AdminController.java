package com.bromel.spring_security_demo.controller.admin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping("/api/v1")
public class AdminController {

    @GetMapping("/vipZone")
    public String vip(){
        return "VipZone";
    }



    @GetMapping("/normalZone")
    public String normal(){
        return "NormalZone";
    }
}
