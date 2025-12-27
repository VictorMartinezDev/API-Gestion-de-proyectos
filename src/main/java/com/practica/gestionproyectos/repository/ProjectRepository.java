package com.practica.gestionproyectos.repository;

import com.practica.gestionproyectos.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project,Long> {

    List<Project> findByUser_Id(Long userId);

    Optional<Project> findByIdAndUser_Email(Long id, String userEmail);
}
