package com.jakgu.shareidea.controller;

import com.jakgu.shareidea.service.ProblemService;
import com.jakgu.shareidea.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class LoginController {

    private final UserService userService;
    private final ProblemService problemService;

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalProblems", problemService.countAllProblems());
        model.addAttribute("unansweredProblems", problemService.countAllUnsolvedProblems());
        return "login";
    }
}

