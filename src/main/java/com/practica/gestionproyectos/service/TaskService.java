package com.practica.gestionproyectos.service;

import com.practica.gestionproyectos.dto.TaskDTO;
import com.practica.gestionproyectos.exception.ResourceNotFoundException;
import com.practica.gestionproyectos.model.Project;
import com.practica.gestionproyectos.model.Task;
import com.practica.gestionproyectos.model.User;
import com.practica.gestionproyectos.repository.ProjectRepository;
import com.practica.gestionproyectos.repository.TaskRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskService {

    private final TaskRepository taskRepository;
    private final ProjectRepository projectRepository;
    public TaskService(TaskRepository taskRepository, ProjectRepository projectRepository) {
        this.taskRepository = taskRepository;
        this.projectRepository = projectRepository;
    }

    public TaskDTO addTask(Long id, TaskDTO taskDTO) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Project project = projectRepository.findByIdAndUser_Email(id, email).orElseThrow( () -> new ResourceNotFoundException("Proyecto no encontrado"));

        Task task = new Task();
        task.setTitle(taskDTO.getTitle());
        task.setStatus(taskDTO.getStatus());
        task.setEndDate(taskDTO.getEndDate());
        task.setProject(project);

        taskRepository.save(task);
        return mapToDTO(task);
    }

    public List<TaskDTO> getAllTasks(Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Project project = projectRepository.findByIdAndUser_Email(id, email).orElseThrow( () -> new RuntimeException("Proyecto no encontrado"));

        List<TaskDTO>  taskDTOList = taskRepository.findByProject_Id(id).stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());

        return taskDTOList;

    }

    private TaskDTO mapToDTO(Task task){
        TaskDTO taskDTO = new TaskDTO();
        taskDTO.setId(task.getId());
        taskDTO.setTitle(task.getTitle());
        taskDTO.setStatus(task.getStatus());
        taskDTO.setEndDate(task.getEndDate());

        return taskDTO;
    }
}
