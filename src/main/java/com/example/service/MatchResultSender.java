package com.example.service;

import com.example.config.RabbitMQConfig;
import com.example.model.MatchResult;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MatchResultSender {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    public void sendMatchResult(MatchResult matchResult) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.MATCH_EXCHANGE,
                RabbitMQConfig.MATCH_RESULT_ROUTING_KEY,
                matchResult
        );
        System.out.println("比赛结果消息已发送: " + matchResult);
    }
}
