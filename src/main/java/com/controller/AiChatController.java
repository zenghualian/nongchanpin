package com.controller;

import com.service.AiCustomerService;
import org.springframework.web.bind.annotation.*; // 一次性导入所有 Web 注解
import javax.annotation.Resource;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/front/api") // 匹配前端路径前缀
public class AiChatController {

    @Resource
    private AiCustomerService aiCustomerService;

    @PostMapping("/ai/chat")
    public Map<String, String> chat(@RequestBody Map<String, String> params) {
        String question = params.get("question");
        String answer = aiCustomerService.chat(question);

        HashMap<String, String> result = new HashMap<>();
        result.put("answer", answer); // 这里 key 必须是 "answer"
        return result;
    }
}