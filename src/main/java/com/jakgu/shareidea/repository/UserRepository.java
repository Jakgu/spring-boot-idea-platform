package com.jakgu.shareidea.repository;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.jakgu.shareidea.model.User;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByNick(String nick);
    boolean existsByUsername(String username);
    Optional<User> findByUsername(String username);

}