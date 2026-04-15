package com.jakgu.shareidea.controller;
import com.jakgu.shareidea.service.ProblemService;
import org.springframework.stereotype.Controller;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;
import com.jakgu.shareidea.model.User;
import com.jakgu.shareidea.service.UserService;

@Controller
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final ProblemService problemService;

}
