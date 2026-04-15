package com.jakgu.shareidea.model;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Fetch;

import java.util.Set;
import java.util.HashSet;

@Entity
@Table(name = "problems")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Problem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "author_id", nullable = false, updatable = false)
    private User questioner;
    @CreationTimestamp
    @Column(name = "publication",nullable = false, updatable = false)
    private LocalDateTime publication;
    @Column(nullable = false, length = 200)
    private String title;
    @Column(columnDefinition = "TEXT", nullable = false)
    private String question;
    @OneToMany(mappedBy = "problem",fetch = FetchType.LAZY,cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Set<Idea> ideas = new HashSet<>();
}
