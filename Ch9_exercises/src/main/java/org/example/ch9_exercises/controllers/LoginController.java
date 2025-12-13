package org.example.ch9_exercises.controllers;

import org.example.ch9_exercises.services.LoginProcessor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final LoginProcessor loginProcessor;

    public LoginController(LoginProcessor loginProcessor) {
        this.loginProcessor = loginProcessor;
    }

    @GetMapping("/")
    public String loginGet() {
        return "LoginPage.html";
    }

    @PostMapping("/")
    public String loginPost(@RequestParam String username,
                            @RequestParam String password,
                            Model model
    ) {
        loginProcessor.setUsername(username);
        loginProcessor.setPassword(password);

        boolean loggedIn = loginProcessor.login();

        //if (loggedIn) {
        //    model.addAttribute("message", "YOU ARE LOGGED IN");
        //} else {
        //    model.addAttribute("message", "LOGIN FAILED");
        //}

        if (loggedIn) {
            return "redirect:/main";
        }

        model.addAttribute("message", "login failed");
        return "LoginPage.html";
    }
}
