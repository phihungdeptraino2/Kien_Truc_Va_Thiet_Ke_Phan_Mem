package com.example.demo.service1;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Service1Controller {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    // API để kích hoạt Service 1
    // Gọi: POST http://localhost:8080/service1/gui-event?message=Hello
    @PostMapping("/service1/gui-event")
    public String pushEvent(@RequestParam String message) {

        System.out.println("SERVICE 1: Đang đẩy event vào RabbitMQ...");

        // Gửi tin nhắn vào hàng đợi "demo_queue"
        rabbitTemplate.convertAndSend("demo_queue", message);

        return "Service 1: Đã gửi sự kiện thành công!";
    }
}