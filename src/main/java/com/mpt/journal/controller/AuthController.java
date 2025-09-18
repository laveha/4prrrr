package com.mpt.journal.controller;

import com.mpt.journal.service.UserService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@Validated
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) { this.userService = userService; }

    @GetMapping("/login")
    public String login() { return "login"; }

    @GetMapping("/register")
    public String registerForm() { return "register"; }

    @PostMapping("/register")
    public String register(@RequestParam @NotBlank @Size(min=3, max=50) String username,
                           @RequestParam @NotBlank @Size(min=8, max=100) String password,
                           @RequestParam(defaultValue = "USER") String role,
                           Model model) {
        if (!password.matches("^(?=.*[A-Za-z])(?=.*\\d)(?=.*[!@#$%^&*()_+\"'.,:;{}\\[\\]\\-]).{8,}$")) {
            model.addAttribute("error", "Пароль должен быть >=8 символов, содержать цифру и спецсимвол");
            return "register";
        }
        userService.register(username, password, role.toUpperCase());
        return "redirect:/login?registered";
    }
}


