package com.duoc.LearningPlatformValidation.dto;

import java.util.List;

public class InscripcionRequest {
    private Long estudianteId;
    private List<Long> cursosIds;

    public InscripcionRequest() {
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public List<Long> getCursosIds() {
        return cursosIds;
    }

    public void setCursosIds(List<Long> cursosIds) {
        this.cursosIds = cursosIds;
    }
}