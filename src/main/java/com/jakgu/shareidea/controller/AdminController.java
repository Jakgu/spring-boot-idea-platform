package com.jakgu.shareidea.controller;

import com.jakgu.shareidea.repository.UserRepository;
import com.jakgu.shareidea.service.ProblemService;
import com.jakgu.shareidea.service.RegistrationToggleService;
import com.jakgu.shareidea.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final UserService userService;
    private final ProblemService problemService;
    private final RegistrationToggleService service;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        model.addAttribute("enabled", service.isEnabled());
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalProblems", problemService.countAllProblems());
        model.addAttribute("unansweredProblems", problemService.countAllUnsolvedProblems());
        return "admin-dashboard";
    }

    @PostMapping("/toggle-registration")
    public String toggleRegistration(@RequestParam boolean enabled) {
        service.setEnabled(enabled);
        return "redirect:/admin";
    }

    @PostMapping("/toggle-user")
    public String toggleUser(@RequestParam Long id) {
        userRepository.findById(id).ifPresent(user -> {
            user.setBanned(!user.isBanned());
            userRepository.save(user);
        });
        return "redirect:/admin";
    }
}

