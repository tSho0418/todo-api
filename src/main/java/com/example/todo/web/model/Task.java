package com.example.todo.web.model;

import com.google.errorprone.annotations.InlineMeValidationDisabled;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import org.springframework.cglib.core.Local;

@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(name = "tasks")
@Data
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, length = 100)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Min(1)
    @Max(3)
    @Column(nullable = false)
    private int priority;

    @Column(nullable = false)
    private boolean completed = false;

    @Column(name = "dead_line", updatable = true)
    private LocalDateTime deadline;

    @Column(name = "belongs_to", nullable = true)
    private Integer belongsTo;

    @CreatedDate
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at", updatable = true)
    private LocalDateTime updatedAt;
}
