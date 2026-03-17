package com.scm.controllers;

import com.scm.services.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import java.util.Map;

@Controller
@RequestMapping("/user/chat")
public class ChatController {

    @Autowired
    private ChatService chatService;

    @GetMapping
    public String chatPage(Model model) {
        return "user/chat"; // Loads templates/user/chat.html
    }

    @PostMapping("/send")
    @ResponseBody
    public Map<String, String> sendMessage(@RequestBody Map<String, String> payload) {
        String userMessage = payload.get("message");
        String aiResponse = chatService.getAIResponse(userMessage);
        return Map.of("reply", aiResponse);
    }
}
