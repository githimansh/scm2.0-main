package com.scm.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import com.scm.entities.MessageEntity;
import com.scm.helpers.Message;
import com.scm.helpers.MessageType;
import com.scm.services.MessageService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class MessageController {

    @Autowired
    private MessageService messageService;

    // Show message form
    @GetMapping("/message")
    public String showMessageForm(Model model) {
        model.addAttribute("messageForm", new MessageEntity());
        return "user/add_message";
    }

    // Handle message form submission
    @PostMapping("/message")
    public String saveMessage(@ModelAttribute("messageForm") MessageEntity messageEntity,
                              HttpSession session) {

        messageService.save(messageEntity);

        session.setAttribute("message", Message.builder()
                .content("Your message has been sent successfully!")
                .type(MessageType.green)
                .build());

        return "redirect:/user/message";
    }
}
