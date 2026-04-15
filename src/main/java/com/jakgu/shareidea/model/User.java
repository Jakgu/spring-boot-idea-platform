package com.jakgu.shareidea.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @CreationTimestamp
    @Column(name = "registration",nullable = false, updatable = false)
    private LocalDateTime registration;
    @Column(nullable = false, unique = true, updatable = false, length = 50)
    private String nick;
    @Column(columnDefinition = "TEXT")
    private String info;
    @Column(nullable = false, unique = true, length = 100)
    private String username;  

    @Column(nullable = false, length = 200)
    private String password; 

    @Column(nullable = false, length = 20)
    private String role; 

    @Column(nullable = false)
    private boolean banned = false;

}


