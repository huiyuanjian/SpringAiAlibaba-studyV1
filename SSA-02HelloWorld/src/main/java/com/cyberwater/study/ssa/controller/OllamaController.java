package com.cyberwater.study.ssa.controller;

import jakarta.annotation.Resource;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
public class OllamaController {

    @Resource
    @Qualifier("ollamaChatModel")
    private ChatModel chatModel;

    @GetMapping("/ollama/doChat")
    public String doChat(@RequestParam(name = "msg",defaultValue = "你是谁？") String msg) {
        String result = chatModel.call(msg);
        System.out.println(result);
        return result;
    }

    @GetMapping("/ollama/streamChat")
    public Flux<String> streamChat(@RequestParam(name = "msg",defaultValue = "你是谁？") String msg) {
        return chatModel.stream(msg);
    }

}
