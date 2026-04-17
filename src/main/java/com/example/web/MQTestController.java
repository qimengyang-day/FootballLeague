package com.example.web;

import com.example.model.MatchResult;
import com.example.service.MatchResultSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/mq")
public class MQTestController {

    @Autowired
    private MatchResultSender matchResultSender;

    @GetMapping("/test")
    public String testMQ() {
        // 创建测试比赛结果
        MatchResult matchResult = new MatchResult();
        matchResult.setRid(1);
        matchResult.setRleague("英超联赛");
        matchResult.setRmatchDate("2026-04-17");
        matchResult.setRhomeTeam("曼联");
        matchResult.setRguestTeam("利物浦");
        matchResult.setWinner("曼联");
        matchResult.setScore("3-2");
        matchResult.setHomeGoals(3);
        matchResult.setGuestGoals(2);
        matchResult.setMatchId(1);

        // 发送消息到RabbitMQ
        matchResultSender.sendMatchResult(matchResult);

        return "比赛结果消息已发送到RabbitMQ，请到控制台查看日志";
    }
}
