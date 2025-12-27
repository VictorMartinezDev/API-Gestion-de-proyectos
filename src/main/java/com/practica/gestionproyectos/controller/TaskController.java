package com.practica.gestionproyectos.controller;

import com.practica.gestionproyectos.dto.TaskDTO;
import com.practica.gestionproyectos.service.TaskService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class TaskController {

    private final TaskService taskService;
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/projects/{id}/tasks")
    public ResponseEntity<TaskDTO> createTask(@PathVariable Long id, @RequestBody TaskDTO taskDTO) {

        return new ResponseEntity<>(taskService.addTask(id, taskDTO), HttpStatus.CREATED);
    }

    @GetMapping("/projects/{id}/tasks")
    public ResponseEntity<List<TaskDTO>> getAllTask(@PathVariable Long id) {
        return ResponseEntity.ok(taskService.getAllTasks(id));
    }
}
