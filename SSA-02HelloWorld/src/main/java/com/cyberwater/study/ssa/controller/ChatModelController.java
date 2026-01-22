package com.cyberwater.study.ssa.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatModelController {

    @Resource
    @Qualifier("dashscopeChatModel")
    private ChatModel dashScopeChatModel;

    @Resource
    private ChatClient chatClient;

    @GetMapping("/chatModel/doChat")
    public String chatModelDoChat(@RequestParam(name = "msg",defaultValue = "你是谁？") String msg) {
        String result = dashScopeChatModel.call(msg);
        System.out.println(result);
        return result;
    }

}
