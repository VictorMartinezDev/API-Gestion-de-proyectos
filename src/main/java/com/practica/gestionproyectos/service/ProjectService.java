package com.practica.gestionproyectos.service;

import com.practica.gestionproyectos.dto.ProjectDTO;
import com.practica.gestionproyectos.exception.ResourceNotFoundException;
import com.practica.gestionproyectos.model.Project;
import com.practica.gestionproyectos.model.Task;
import com.practica.gestionproyectos.model.User;
import com.practica.gestionproyectos.repository.ProjectRepository;
import com.practica.gestionproyectos.repository.UserRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProjectService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;

    public ProjectService(ProjectRepository projectRepository,  UserRepository userRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
    }

    public ProjectDTO addProject(ProjectDTO projectDTO) {

        Project project = new Project();
        project.setName(projectDTO.getName());
        project.setDescription(projectDTO.getDescription());
        project.setCreationDate(projectDTO.getStartDate());

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
        project.setUser(user);

        Project project1 = projectRepository.save(project);

        ProjectDTO projectDTO1 = mapToDTO(project1);
        return projectDTO1;
    }

    public List<ProjectDTO> getAllProjects() {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        User user = userRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("Usuario no encontrado"));
        List<Project> projectList = projectRepository.findByUser_Id(user.getId());


        List<ProjectDTO> projectDTOList = projectList.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());

        return projectDTOList;
    }

    public ProjectDTO updateProject(Long id, ProjectDTO projectDTO) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Project project = projectRepository.findByIdAndUser_Email(id, email)
                .orElseThrow(()-> new ResourceNotFoundException(
                        "El proyecto no existe o no pertenece al usuario"));

        project.setName(projectDTO.getName());
        project.setDescription(projectDTO.getDescription());

        return mapToDTO(projectRepository.save(project));
    }

    public void deleteProject(Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();

        Optional<Project> project = projectRepository.findByIdAndUser_Email(id, email);

        if (project.isEmpty()){
            throw new ResourceNotFoundException("El proyecto no existe o no pertenece al usuario");
        }

        projectRepository.delete(project.get());
    }

    private ProjectDTO mapToDTO(Project project) {
        ProjectDTO projectDTO = new ProjectDTO();
        projectDTO.setId(project.getId());
        projectDTO.setName(project.getName());
        projectDTO.setDescription(project.getDescription());
        projectDTO.setStartDate(project.getCreationDate());
        return projectDTO;
    }
}
