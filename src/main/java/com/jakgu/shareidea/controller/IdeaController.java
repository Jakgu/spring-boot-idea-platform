package com.jakgu.shareidea.controller;
import com.jakgu.shareidea.model.Idea;
import com.jakgu.shareidea.model.Problem;
import com.jakgu.shareidea.model.User;
import com.jakgu.shareidea.repository.ProblemRepository;
import com.jakgu.shareidea.repository.UserRepository;
import com.jakgu.shareidea.service.IdeaService;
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
@RequestMapping("/ideas")
public class IdeaController {

    private final IdeaService ideaService;
    private final UserService userService;
    private final ProblemService problemService;
    private final ProblemRepository problemRepository;
    private final UserRepository userRepository;

    @GetMapping("/add/{problemId}")
    public String showAddIdeaForm(@PathVariable Long problemId, Model model) {
        Problem problem = problemRepository.findById(problemId)
                .orElseThrow(() -> new IllegalArgumentException("Problem not found"));

        Idea idea = new Idea();
        idea.setProblem(problem);

        model.addAttribute("idea", idea);
        model.addAttribute("users", userRepository.findAll());
        model.addAttribute("problem", problem);
        model.addAttribute("totalUsers", userService.countAllUsers());
        model.addAttribute("totalProblems", problemService.countAllProblems());
        model.addAttribute("unansweredProblems", problemService.countAllUnsolvedProblems());

        return "add-idea";
    }

    @PostMapping("/add")
    public String processAddIdea(@ModelAttribute("idea") Idea idea,
                                 @AuthenticationPrincipal UserDetails currentUser) {

        User user = userRepository.findByUsername(currentUser.getUsername())
                .orElseThrow(() -> new RuntimeException("User not found"));

        idea.setOriginator(user);
        ideaService.addIdea(idea);

        return "redirect:/problems/list";
    }

}

