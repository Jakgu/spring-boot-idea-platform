package com.jakgu.shareidea.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jakgu.shareidea.model.Problem;

@Repository
public interface ProblemRepository extends JpaRepository<Problem, Long> {
    long countByIdeasIsEmpty();
}