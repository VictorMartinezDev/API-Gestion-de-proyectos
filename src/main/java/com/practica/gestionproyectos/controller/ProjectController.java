package com.practica.gestionproyectos.controller;

import com.practica.gestionproyectos.dto.ProjectDTO;
import com.practica.gestionproyectos.model.Project;
import com.practica.gestionproyectos.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ProjectController {

    private final ProjectService projectService;
    public ProjectController(ProjectService projectService){
        this.projectService = projectService;
    }

    @PostMapping("/projects")
    public ResponseEntity<ProjectDTO> createProject(@RequestBody @Valid ProjectDTO projectDTO){

        return ResponseEntity.status(HttpStatus.CREATED).body(projectService.addProject(projectDTO));
    }

    @GetMapping("/projects")
    public ResponseEntity<List<ProjectDTO>> getAllProjects(){
        return ResponseEntity.status(HttpStatus.OK).body(projectService.getAllProjects());
    }

    @PutMapping("/projects/{id}")
    public ResponseEntity<ProjectDTO> updateProject(@PathVariable Long id, @RequestBody ProjectDTO projectDTO){
        return ResponseEntity.status(HttpStatus.OK).body(projectService.updateProject(id, projectDTO));
    }

    @DeleteMapping("/projects/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id){
        projectService.deleteProject(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
