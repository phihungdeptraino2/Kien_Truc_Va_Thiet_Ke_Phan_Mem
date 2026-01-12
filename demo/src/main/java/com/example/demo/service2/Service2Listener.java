package com.example.demo.service2;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class Service2Listener {

    // Lắng nghe tại hàng đợi "demo_queue"
    @RabbitListener(queues = "demo_queue")
    public void xuLyEvent(String message) {
        System.out.println("--------------------------------------");
        System.out.println("SERVICE 2: Phát hiện có event mới!");
        System.out.println("NỘI DUNG XỬ LÝ: " + message);
        System.out.println("--------------------------------------");
    }
}