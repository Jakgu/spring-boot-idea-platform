package com.jakgu.shareidea.controller;

import com.jakgu.shareidea.model.User;
import com.jakgu.shareidea.repository.UserRepository;
import com.jakgu.shareidea.service.ProblemService;
import com.jakgu.shareidea.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final UserService userService;
    private final ProblemService problemService;

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalProblems", problemService.countAllProblems());
        model.addAttribute("unansweredProblems", problemService.countAllUnsolvedProblems());
        userService.createAdmin();
        return "index";
    }
}
