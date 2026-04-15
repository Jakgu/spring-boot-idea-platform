package com.jakgu.shareidea.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.jakgu.shareidea.model.Idea;

import java.util.Optional;

@Repository
public interface IdeaRepository extends JpaRepository<Idea, Long>{
    Optional<Idea> findByIdAndProblemId(Long id, Long problemId);

}
