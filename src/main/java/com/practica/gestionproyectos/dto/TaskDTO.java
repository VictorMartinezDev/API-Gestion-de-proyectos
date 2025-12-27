package com.practica.gestionproyectos.dto;

import com.practica.gestionproyectos.model.Project;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;

public class TaskDTO {

    private Long id;
    @NotBlank
    private String title;
    @NotBlank
    private String status;
    private LocalDate endDate;

    public TaskDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

}
