package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.model.User;
import com.example.demo.repository.MessageRepository;
import com.example.demo.repository.UserRepository;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")   
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ---------- Dashboard ----------
    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("students", userRepository.findByRole("ROLE_STUDENT").size());
        model.addAttribute("teachers", userRepository.findByRole("ROLE_TEACHER").size());
        model.addAttribute("messages", messageRepository.count());
        return "admin/dashboard";
    }

    // ---------- Listes ----------
    @GetMapping("/students")
    public String students(Model model) {
        model.addAttribute("title", "Students List");
        model.addAttribute("users", userRepository.findByRole("ROLE_STUDENT"));
        return "admin/users";
    }

    @GetMapping("/teachers")
    public String teachers(Model model) {
        model.addAttribute("title", "Teachers List");
        model.addAttribute("users", userRepository.findByRole("ROLE_TEACHER"));
        return "admin/users";
    }

    // ---------- Ajout / modification ----------

    @GetMapping("/users/new")
    public String newUser(@RequestParam(defaultValue = "ROLE_STUDENT") String role, Model model) {
        User u = new User();
        if ("ROLE_TEACHER".equals(role) || "ROLE_USER".equals(role) || "ROLE_ADMIN".equals(role)) {
            u.setRole(role);
        } else {
            u.setRole("ROLE_STUDENT");
        }
        model.addAttribute("user", u);
        return "admin/user-form";
    }

    @GetMapping("/users/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        User u = userRepository.findById(id).orElseThrow();
        u.setPassword(""); 
        model.addAttribute("user", u);
        return "admin/user-form";
    }

    @PostMapping("/users/save")
    public String save(@Valid @ModelAttribute("user") User user, BindingResult result) {
        boolean isNew = user.getId() == null;
        boolean blankPwd = user.getPassword() == null || user.getPassword().isBlank();

        if (isNew && blankPwd) {
            result.rejectValue("password", "empty", "Password is required");
        }
        // username unique
        if (user.getUsername() != null) {
            userRepository.findByUsername(user.getUsername()).ifPresent(existing -> {
                if (user.getId() == null || !existing.getId().equals(user.getId())) {
                    result.rejectValue("username", "duplicate", "Username already exists");
                }
            });
        }
        
        if (!"ROLE_USER".equals(user.getRole()) && !"ROLE_STUDENT".equals(user.getRole())
                && !"ROLE_TEACHER".equals(user.getRole()) && !"ROLE_ADMIN".equals(user.getRole())) {
            result.rejectValue("role", "invalid", "Invalid role");
        }
        if (result.hasErrors()) {
            return "admin/user-form";
        }

        if (blankPwd) {
            
            user.setPassword(userRepository.findById(user.getId()).orElseThrow().getPassword());
        } else {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        userRepository.save(user);
        return redirectByRole(user.getRole());
    }

    // ---------- Suppression ----------
    @PostMapping("/users/{id}/delete")
    public String delete(@PathVariable Long id) {
        User u = userRepository.findById(id).orElseThrow();
        String role = u.getRole();
        userRepository.deleteById(id);
        return redirectByRole(role);
    }

    // ---------- Messages ----------
    @GetMapping("/messages")
    public String messages(Model model) {
        model.addAttribute("messages", messageRepository.findAll());
        return "admin/messages";
    }

    @PostMapping("/messages/{id}/delete")
    public String deleteMessage(@PathVariable Long id) {
        messageRepository.deleteById(id);
        return "redirect:/admin/messages";
    }

    private String redirectByRole(String role) {
        return "ROLE_TEACHER".equals(role) ? "redirect:/admin/teachers" : "redirect:/admin/students";
    }
}