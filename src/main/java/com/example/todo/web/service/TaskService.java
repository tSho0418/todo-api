package com.example.todo.web.service;

import com.example.todo.web.model.Task;
import com.example.todo.web.repository.TaskRepository;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.ResponseBody;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;

    public List<Task> getAllTasks(){
        return taskRepository.findAllByOrderByDeadlineDesc();
    }

    public Task getTask(int id){
        return taskRepository.findById((long) id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    public List<Task> getTasksByBelongsTo(Integer id){
        return taskRepository.findByBelongsTo(id);
    }

    public Task createTask(Task task){
        return taskRepository.save(task);
    }

    public Task updateTask(int id, Task taskDetails){
        Task task = taskRepository.findById((long) id)
                .orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
        task.setTitle(taskDetails.getTitle());
        task.setDescription(taskDetails.getDescription());
        task.setPriority(taskDetails.getPriority());
        task.setCompleted(taskDetails.isCompleted());
        task.setDeadline(taskDetails.getDeadline());
        task.setBelongsTo(taskDetails.getBelongsTo());

        task.setUpdatedAt(LocalDateTime.now());

        return taskRepository.save(task);
    }

    public void deleteTask(int id) {
        if (!taskRepository.existsById((long) id)) {
            throw new RuntimeException("Task not found with id: " + id);
        }
        taskRepository.deleteById((long) id);
    }
}
