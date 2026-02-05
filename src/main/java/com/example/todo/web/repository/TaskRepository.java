package com.example.todo.web.repository;

import com.example.todo.web.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByBelongsTo(Integer belongsTo);
    List<Task> findAllByOrderByDeadlineDesc();
}
