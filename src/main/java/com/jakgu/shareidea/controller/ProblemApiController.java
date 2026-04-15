package com.jakgu.shareidea.controller;

import com.jakgu.shareidea.dto.ProblemDto;
import com.jakgu.shareidea.model.Problem;
import com.jakgu.shareidea.service.ProblemService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/problems")
@RequiredArgsConstructor
public class ProblemApiController {

    private final ProblemService problemService;

    @GetMapping("/{id}")
    public ResponseEntity<ProblemDto> getProblem(@PathVariable Long id) {

        return problemService.getProblemById(id)
                .map(problem -> ResponseEntity.ok(toDto(problem)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    private ProblemDto toDto(Problem problem) {
        return ProblemDto.builder()
                .questionerNick(problem.getQuestioner().getNick())
                .publication(problem.getPublication())
                .title(problem.getTitle())
                .question(problem.getQuestion())
                .build();
    }
}