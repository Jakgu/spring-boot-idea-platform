package com.jakgu.shareidea.controller;

import com.jakgu.shareidea.service.ProblemService;
import com.jakgu.shareidea.service.RegistrationToggleService;
import com.jakgu.shareidea.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class RegistrationController {

    private final UserService userService;
    private final ProblemService problemService;

    private final RegistrationToggleService registrationToggleService;

    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalProblems", problemService.countAllProblems());
        model.addAttribute("unansweredProblems", problemService.countAllUnsolvedProblems());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String nick,
            @RequestParam String info,
            @RequestParam String username,
            @RequestParam String password,
            Model model
    ) {
        if (registrationToggleService.isEnabled()) {
            try {
                userService.register(nick, info, username, password);
            } catch (IllegalArgumentException e) {
                model.addAttribute("error", e.getMessage());
                model.addAttribute("totalUsers", userService.countAllUsers());
                model.addAttribute("totalProblems", problemService.countAllProblems());
                model.addAttribute("unansweredProblems", problemService.countAllUnsolvedProblems());
                return "register";
            }
        }
        return "redirect:/";
    }
}

