package com.jakgu.shareidea.service;

import com.jakgu.shareidea.model.Idea;
import com.jakgu.shareidea.repository.IdeaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class IdeaService {

    private final IdeaRepository ideaRepository;

    public Idea addIdea(Idea idea) {
        return ideaRepository.save(idea);
    }

    public Optional<Idea> getIdeaForProblem(Long ideaId, Long problemId) {
        return ideaRepository.findByIdAndProblemId(ideaId, problemId);
    }
}
