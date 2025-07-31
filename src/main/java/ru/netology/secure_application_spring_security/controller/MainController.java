package ru.netology.secure_application_spring_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MainController {

    @GetMapping("/public")
    public String publicEndpoint() {
        return "Это публичный endpoint, доступен всем";
    }

    @GetMapping("/private")
    public String privateEndpoint() {
        return "Это приватный endpoint, только для авторизованных пользователей";
    }

    @GetMapping("/admin")
    public String adminEndpoint() {
        return "Это endpoint для администраторов";
    }
}