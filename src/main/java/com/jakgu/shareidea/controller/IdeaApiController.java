package com.jakgu.shareidea.controller;

import com.jakgu.shareidea.dto.IdeaDto;
import com.jakgu.shareidea.model.Idea;
import com.jakgu.shareidea.service.IdeaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/problems/{problemId}/ideas")
@RequiredArgsConstructor
public class IdeaApiController {

    private final IdeaService ideaService;

    @GetMapping("/{ideaId}")
    public ResponseEntity<IdeaDto> getIdea(
            @PathVariable Long problemId,
            @PathVariable Long ideaId
    ) {
        return ideaService.getIdeaForProblem(ideaId, problemId)
                .map(idea -> ResponseEntity.ok(toDto(idea)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    private IdeaDto toDto(Idea idea) {
        return IdeaDto.builder()
                .originatorNick(idea.getOriginator().getNick())
                .publication(idea.getPublication())
                .answer(idea.getAnswer())
                .build();
    }
}