package com.example.todo.web.controller;

import com.example.todo.web.service.TaskService;
import org.springframework.stereotype.Controller;
import com.example.todo.web.model.Task;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import java.util.List;

@RestController
@RequiredArgsConstructor
public class TaskController {
    private final TaskService taskService;

    @GetMapping("/api/tasks")
    @ResponseBody
    public List<Task> getTasks(){
        return taskService.getAllTasks();
    }

    @GetMapping("/api/tasks/{id}")
    public List<Task> getTasksByBelongsTo(@PathVariable Integer id){
        return taskService.getTasksByBelongsTo(id);
    }

    @GetMapping("/api/task/{id}")
    public Task getTask(@PathVariable int id){
        return taskService.getTask(id);
    }

    @PostMapping("/api/tasks")
    public Task createTask(@RequestBody Task task){
        return taskService.createTask(task);
    }

    @PutMapping("/api/task/{id}")
    public Task updateTask(@PathVariable int id, @RequestBody Task task){
        return taskService.updateTask(id, task);
    }

    @DeleteMapping("/api/task/{id}")
    public void deleteTask(@PathVariable int id){
        taskService.deleteTask(id);
    }

}
