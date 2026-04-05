package com.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class AiCustomerService {

    @Value("${siliconflow.api-key}")
    private String apiKey;

    @Value("${siliconflow.base-url}")
    private String baseUrl;

    @Value("${siliconflow.model}")
    private String model;

    private final RestTemplate restTemplate = new RestTemplate();

    public String chat(String userQuestion) {
        try {
            // 1. 请求头
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(apiKey);

            // 2. 请求体（和 DeepSeek 格式几乎一样）
            Map<String, Object> requestBody = new HashMap<>();
            requestBody.put("model", model); // 用你选的模型名，比如 deepseek-ai/DeepSeek-V3

            List<Map<String, String>> messages = new ArrayList<>();
            Map<String, String> msg = new HashMap<>();
            msg.put("role", "user");
            msg.put("content", userQuestion);
            messages.add(msg);

            requestBody.put("messages", messages);
            requestBody.put("temperature", 0.7);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);

            // 3. 调用 SiliconFlow API
            String url = baseUrl + "/v1/chat/completions";
            ResponseEntity<Map> response = restTemplate.postForEntity(url, entity, Map.class);

            // 4. 解析回复（和之前一样）
            Map<String, Object> body = response.getBody();
            if (body == null) return "抱歉，AI 暂时无法回复";List<Map<String, Object>> choices = (List<Map<String, Object>>) body.get("choices");
            if (choices == null || choices.isEmpty()) return "抱歉，AI 暂时无法回复";

            Map<String, Object> choice = choices.get(0);
            Map<String, String> message = (Map<String, String>) choice.get("message");
            return message.get("content");
        } catch (Exception e) {
            e.printStackTrace();
            return "抱歉，服务暂时不可用，请稍后再试";
        }
    }
}