package com.duoc.LearningPlatformValidation.dto;

public class CursoInscritoResponse {

    private Long cursoId;
    private String nombre;
    private Integer costo;

    public CursoInscritoResponse() {
    }

    public CursoInscritoResponse(Long cursoId, String nombre, Integer costo) {
        this.cursoId = cursoId;
        this.nombre = nombre;
        this.costo = costo;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public void setCursoId(Long cursoId) {
        this.cursoId = cursoId;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getCosto() {
        return costo;
    }

    public void setCosto(Integer costo) {
        this.costo = costo;
    }
}