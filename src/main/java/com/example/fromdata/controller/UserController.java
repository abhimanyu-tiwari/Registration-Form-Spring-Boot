package com.example.fromdata.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.fromdata.model.user1;
import com.example.fromdata.repoge.UserRepository;
import com.example.fromdata.service.EmailService;

@Controller
public class UserController {

    @Autowired
    private UserRepository repo;

    @Autowired
    private EmailService emailService;

    @PostMapping("/saveUser")
    public String saveUser(@ModelAttribute user1 user) {

        repo.save(user);

        emailService.sendThanksMail(
                user.getEmail(),
                user.getName(),
                user.getPassword()
        );

        return "redirect:/";
    }

    @GetMapping("/test")
    public String test() {
        user1 user = new user1("Test", "test@gmail.com", 9999999999L, "test123");
        repo.save(user);

        emailService.sendThanksMail(
                user.getEmail(),
                user.getName(),
                user.getPassword()
        );

        return "redirect:/";
    }

    @GetMapping("/delete")
    public String delete() {
        repo.deleteAll();
        return "redirect:/";
    }
}
