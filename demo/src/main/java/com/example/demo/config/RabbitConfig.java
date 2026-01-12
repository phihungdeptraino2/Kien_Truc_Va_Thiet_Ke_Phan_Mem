package com.example.demo.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    // Tạo hàng đợi tên là "demo_queue"
    @Bean
    public Queue myQueue() {
        return new Queue("demo_queue", true); // true = Bền vững (không mất khi tắt app)
    }
}
