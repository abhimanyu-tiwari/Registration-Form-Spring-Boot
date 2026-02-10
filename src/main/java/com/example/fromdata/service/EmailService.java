package com.example.fromdata.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendThanksMail(String to, String name, String password) {

        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);

            message.setSubject("Thanks for Registration - " + System.currentTimeMillis());

            message.setText(
                    "Hello " + name + ",\n\n" +
                    "Thanks for registering.\n\n" +
                    "Your login details:\n" +
                    "Email: " + to + "\n" +
                    "Password: " + password + "\n\n" +
                    "Regards,\nTeam"
            );

            mailSender.send(message);
            System.out.println("MAIL SENT TO: " + to);

        } catch (Exception e) {
            System.out.println("MAIL FAILED: " + e.getMessage());
        }
    }
}
