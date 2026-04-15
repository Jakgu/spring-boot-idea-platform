package com.jakgu.shareidea.controller;

import com.jakgu.shareidea.model.Problem;
import com.jakgu.shareidea.model.User;
import com.jakgu.shareidea.repository.UserRepository;
import com.jakgu.shareidea.service.ProblemService;
import com.jakgu.shareidea.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
@RequestMapping("/problems")
public class ProblemController {

    private final ProblemService problemService;
    private final UserRepository userRepository;

    private final UserService userService;

    @GetMapping("/list")
    public String listProblems(Model model) {
        model.addAttribute("problems", problemService.getAllProblems());
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalProblems", problemService.countAllProblems());
        model.addAttribute("unansweredProblems", problemService.countAllUnsolvedProblems());
        return "problems-list";
    }

    @GetMapping("/add")
    public String showAddProblemForm(Model model) {
        model.addAttribute("problem", new Problem());
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalProblems", problemService.countAllProblems());
        model.addAttribute("unansweredProblems", problemService.countAllUnsolvedProblems());
        return "add-problem";
    }

    @PostMapping("/add")
    public String processAddProblem(@ModelAttribute("problem") Problem problem,
                                    @AuthenticationPrincipal UserDetails currentUser, Model model) {

        User user = userRepository.findByUsername(currentUser.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        problem.setQuestioner(user);
        Problem saved = problemService.addProblem(problem);
        model.addAttribute("id", saved.getId());
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalProblems", problemService.countAllProblems());
        model.addAttribute("unansweredProblems", problemService.countAllUnsolvedProblems());
        return "problem-added";

    }
}