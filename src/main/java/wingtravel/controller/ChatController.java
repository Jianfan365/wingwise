package wingtravel.controller;

import lombok.AllArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import reactor.core.publisher.Flux;


import java.io.IOException;


@AllArgsConstructor
@RestController
@RequestMapping("/ai")
public class ChatController {

    private final ChatClient chatClient;

    @PostMapping(value = "/chat")
    public SseEmitter chat(@RequestBody ChatRequest request) {
        SseEmitter emitter = new SseEmitter(60000L); // 设置超时时间为60秒
        
        // 在单独的线程中处理流式响应
        new Thread(() -> {
            try {
                Flux<String> responseFlux = chatClient.prompt()
                        .user(request.getPrompt())
                        .system("直接回答，只输出答案，不要显示思考过程。")
                        .stream()
                        .content();
                
                StringBuilder fullResponse = new StringBuilder();
                
                responseFlux.subscribe(
                    token -> {
                        try {
                            fullResponse.append(token);
                            
                            // 检查是否包含think标签
                            String response = fullResponse.toString();
                            if (response.contains("<think>") && response.contains("</think>")) {
                                // 提取think标签外的内容
                                String outsideThink = extractOutsideThinkTags(response);
                                emitter.send(SseEmitter.event().data(outsideThink));
                            } else {
                                // 如果没有think标签，直接发送内容
                                emitter.send(SseEmitter.event().data(token));
                            }
                        } catch (IOException e) {
                            emitter.completeWithError(e);
                        }
                    },
                    error -> {
                        emitter.completeWithError(error);
                    },
                    () -> {
                        try {
                            emitter.send(SseEmitter.event().data("[DONE]"));
                        } catch (IOException e) {
                            emitter.completeWithError(e);
                        }
                        emitter.complete();
                    }
                );
            } catch (Exception e) {
                emitter.completeWithError(e);
            }
        }).start();
        
        return emitter;
    }
    
    // 提取think标签外的内容
    private String extractOutsideThinkTags(String response) {
        // 移除think标签内的内容，只保留标签外的内容
        return response.replaceAll("\\[\\[.*?\\]\\]", "");
    }
    
    @GetMapping(value = "/chat-stream")
    public SseEmitter chatStream(@RequestParam String data) {
        SseEmitter emitter = new SseEmitter(60000L); // 设置超时时间为60秒
        
        try {
            // 手动解析JSON数据
            String decodedData = java.net.URLDecoder.decode(data, "UTF-8");
            ChatRequest request = parseChatRequest(decodedData);
            
            // 在单独的线程中处理流式响应
            new Thread(() -> {
                try {
                    Flux<String> responseFlux = chatClient.prompt()
                            .user(request.getPrompt())
                            .system("直接回答，只输出答案，不要显示思考过程。")
                            .stream()
                            .content();
                    
                    StringBuilder fullResponse = new StringBuilder();
                    StringBuilder lastFilteredContent = new StringBuilder();
                                    
                    responseFlux.subscribe(
                        token -> {
                            try {
                                fullResponse.append(token);
                                                
                                // 检查是否包含think标签
                                String response = fullResponse.toString();
                                String filteredResponse = extractOutsideThinkTags(response);
                                                
                                // 只发送新增的过滤后内容
                                if (filteredResponse.length() > lastFilteredContent.length()) {
                                    String newContent = filteredResponse.substring(lastFilteredContent.length());
                                    emitter.send(SseEmitter.event().data(newContent));
                                    lastFilteredContent.setLength(0); // 清空
                                    lastFilteredContent.append(filteredResponse);
                                }
                            } catch (IOException e) {
                                emitter.completeWithError(e);
                            }
                        },
                        error -> {
                            emitter.completeWithError(error);
                        },
                        () -> {
                            try {
                                emitter.send(SseEmitter.event().data("[DONE]"));
                            } catch (IOException e) {
                                emitter.completeWithError(e);
                            }
                            emitter.complete();
                        }
                    );
                } catch (Exception e) {
                    emitter.completeWithError(e);
                }
            }).start();
        } catch (Exception e) {
            emitter.completeWithError(e);
        }
        
        return emitter;
    }
    
    // 解析JSON数据
    private ChatRequest parseChatRequest(String data) {
        ChatRequest request = new ChatRequest();
        
        // 简单解析prompt
        int promptStart = data.indexOf("\"prompt\":\"");
        if (promptStart != -1) {
            int promptValueStart = promptStart + 10; // \"prompt\":\"" 的长度
            int promptValueEnd = data.indexOf("\"", promptValueStart);
            if (promptValueEnd != -1) {
                String prompt = data.substring(promptValueStart, promptValueEnd);
                request.setPrompt(prompt);
            }
        }
        
        // 简单解析chatId
        int chatIdStart = data.indexOf("\"chatId\":\"");
        if (chatIdStart != -1) {
            int chatIdValueStart = chatIdStart + 10; // \"chatId\":\"" 的长度
            int chatIdValueEnd = data.indexOf("\"", chatIdValueStart);
            if (chatIdValueEnd != -1) {
                String chatId = data.substring(chatIdValueStart, chatIdValueEnd);
                request.setChatId(chatId);
            }
        }
        
        return request;
    }
    
    // 聊天请求对象
    static class ChatRequest {
        private String prompt;
        private String chatId;
        
        public String getPrompt() {
            return prompt;
        }
        
        public void setPrompt(String prompt) {
            this.prompt = prompt;
        }
        
        public String getChatId() {
            return chatId;
        }
        
        public void setChatId(String chatId) {
            this.chatId = chatId;
        }
    }
}
