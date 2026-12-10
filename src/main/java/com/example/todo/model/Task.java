package com.example.todo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name= "tasks")
@Data
@NoArgsConstructor

public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message="Title is required")
    @Size(max = 150, message="title must be at most 150 characters")
    @Column (nullable = false,length= 150)
    private String title;
    @Size(max=2000, message=" Description must be at most 2000 characters")
    @Column (columnDefinition = "TEXT")
    private String description;
    @Column (nullable = false)
    private boolean done= false;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Priority priority = Priority.MEDIUM;

    private LocalDate dueDate;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    void onCreate() {
        createdAt = LocalDateTime.now();
        if (priority == null) {
            priority = Priority.MEDIUM;
        }
    }

}
