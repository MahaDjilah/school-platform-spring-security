package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Message;
import com.example.demo.repository.MessageRepository;

import jakarta.validation.Valid;

@Controller
public class ContactController {

    @Autowired
    private MessageRepository messageRepository;

    @GetMapping("/contact")
    public String form(Model model) {
        model.addAttribute("msg", new Message());
        return "contact";
    }

    @PostMapping("/contact")
    public String send(@Valid @ModelAttribute("msg") Message msg, BindingResult result) {
        if (result.hasErrors()) {
            return "contact";
        }
        msg.setId(null); 
        messageRepository.save(msg);
        return "redirect:/contact?sent";
    }
}
