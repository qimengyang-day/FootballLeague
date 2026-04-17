package com.example.service;

import com.example.config.RabbitMQConfig;
import com.example.model.MatchResult;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
public class MatchResultReceiver {

    @RabbitListener(queues = RabbitMQConfig.MATCH_RESULT_QUEUE)
    public void receiveMatchResult(MatchResult matchResult) {
        System.out.println("接收到比赛结果消息: " + matchResult);
        // 在这里可以处理比赛结果，例如更新排行榜、发送通知等
        processMatchResult(matchResult);
    }

    private void processMatchResult(MatchResult matchResult) {
        // 模拟处理逻辑
        System.out.println("处理比赛结果: " + matchResult.getRhomeTeam() + " vs " + matchResult.getRguestTeam() + " = " + matchResult.getHomeGoals() + "-" + matchResult.getGuestGoals());
        // 实际应用中，这里可以：
        // 1. 更新球队积分
        // 2. 更新球员数据
        // 3. 发送邮件或短信通知
        // 4. 生成比赛报告
    }
}
