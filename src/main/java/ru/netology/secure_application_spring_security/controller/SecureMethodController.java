package ru.netology.secure_application_spring_security.controller;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.annotation.security.RolesAllowed;

@RestController
@RequestMapping("/api")
public class SecureMethodController {

    @GetMapping("/read")
    @Secured("ROLE_READ")
    public String readData() {
        return "This data is for READ role only";
    }

    @GetMapping("/write")
    @RolesAllowed("ROLE_WRITE")
    public String writeData() {
        return "This data is for WRITE role only";
    }

    @GetMapping("/edit")
    @PreAuthorize("hasRole('WRITE') or hasRole('DELETE')")
    public String editData() {
        return "This data is for WRITE or DELETE roles";
    }

    @GetMapping("/profile")
    public String userProfile(@RequestParam String username, Authentication authentication) {
        if (authentication.getName().equals(username)) {
            return "Profile data for user: " + username;
        }
        throw new AccessDeniedException("You can only view your own profile");
    }

    @GetMapping("/public")
    public String publicData() {
        return "This is public data available to everyone";
    }
}