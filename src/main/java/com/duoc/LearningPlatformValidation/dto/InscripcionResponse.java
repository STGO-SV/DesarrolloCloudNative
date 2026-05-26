package com.duoc.LearningPlatformValidation.dto;

import java.time.LocalDate;
import java.util.List;

public class InscripcionResponse {

    private Long estudianteId;
    private LocalDate fechaInscripcion;
    private List<CursoInscritoResponse> cursos;
    private Integer totalPagar;

    public InscripcionResponse() {
    }

    public InscripcionResponse(Long estudianteId, LocalDate fechaInscripcion, List<CursoInscritoResponse> cursos, Integer totalPagar) {
        this.estudianteId = estudianteId;
        this.fechaInscripcion = fechaInscripcion;
        this.cursos = cursos;
        this.totalPagar = totalPagar;
    }

    public Long getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(Long estudianteId) {
        this.estudianteId = estudianteId;
    }

    public LocalDate getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(LocalDate fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public List<CursoInscritoResponse> getCursos() {
        return cursos;
    }

    public void setCursos(List<CursoInscritoResponse> cursos) {
        this.cursos = cursos;
    }

    public Integer getTotalPagar() {
        return totalPagar;
    }

    public void setTotalPagar(Integer totalPagar) {
        this.totalPagar = totalPagar;
    }
}
