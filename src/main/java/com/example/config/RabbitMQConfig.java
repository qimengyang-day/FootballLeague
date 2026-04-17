package com.example.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    // 队列名称
    public static final String MATCH_RESULT_QUEUE = "match.result.queue";
    // 交换机名称
    public static final String MATCH_EXCHANGE = "match.exchange";
    // 路由键
    public static final String MATCH_RESULT_ROUTING_KEY = "match.result";

    // 创建队列
    @Bean
    public Queue matchResultQueue() {
        return new Queue(MATCH_RESULT_QUEUE, true);
    }

    // 创建交换机
    @Bean
    public DirectExchange matchExchange() {
        return new DirectExchange(MATCH_EXCHANGE);
    }

    // 绑定队列和交换机
    @Bean
    public Binding bindingMatchResultQueue(Queue matchResultQueue, DirectExchange matchExchange) {
        return BindingBuilder.bind(matchResultQueue).to(matchExchange).with(MATCH_RESULT_ROUTING_KEY);
    }
}
