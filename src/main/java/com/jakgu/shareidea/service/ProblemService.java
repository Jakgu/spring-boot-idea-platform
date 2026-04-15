package com.jakgu.shareidea.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import com.jakgu.shareidea.model.Problem;
import com.jakgu.shareidea.repository.ProblemRepository;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProblemService {

    private final ProblemRepository problemRepository;

    public Problem addProblem(Problem problem) {
        return problemRepository.save(problem);
    }

    public List<Problem> getAllProblems() {
        return problemRepository.findAll();
    }

    public long countAllProblems() {
        return problemRepository.count();
    }

    public long countAllUnsolvedProblems() {
        return problemRepository.countByIdeasIsEmpty();
    }

    public Optional<Problem> getProblemById(Long id) {
        return problemRepository.findById(id);
    }

}