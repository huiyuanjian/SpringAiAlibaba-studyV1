package com.cyberwater.study.ssa.controller;


import jakarta.annotation.Resource;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatClientController {

    @Resource
    private ChatClient dashScopeChatClient;

    @GetMapping("/chatClient/doChat")
    public String chatClientDoChat(@RequestParam(name = "msg",defaultValue = "你是谁？") String msg) {
        String result = dashScopeChatClient.prompt().user(msg).call().content();
        System.out.println(result);
        return result;
    }

}
