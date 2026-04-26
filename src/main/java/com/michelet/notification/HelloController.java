package com.michelet.notification;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    @GetMapping("/notifications/hello")
    public String hello() {
        return "hello from notification-service";
    }
}