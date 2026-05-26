package com.duoc.LearningPlatformValidation.controller;

import com.duoc.LearningPlatformValidation.dto.InscripcionRequest;
import com.duoc.LearningPlatformValidation.dto.InscripcionResponse;
import com.duoc.LearningPlatformValidation.model.Inscripcion;
import com.duoc.LearningPlatformValidation.service.InscripcionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inscripciones")
public class InscripcionController {

    private final InscripcionService inscripcionService;

    public InscripcionController(InscripcionService inscripcionService) {
        this.inscripcionService = inscripcionService;
    }

    @GetMapping("/curso/{cursoId}")
    public List<Inscripcion> obtenerPorCurso(@PathVariable Long cursoId){
        return inscripcionService.obtenerPorCurso(cursoId);
    }

    @GetMapping("/estudiante/{estudianteId}")
    public List<Inscripcion> obtenerPorEstudiante(@PathVariable Long estudianteId){
        return inscripcionService.obtenerPorEstudianteId(estudianteId);
    }

    @PostMapping
    public InscripcionResponse crearInscripcion(@RequestBody InscripcionRequest request){
        return inscripcionService.inscribirCursos(request);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id){
        inscripcionService.eliminar(id);
    }
}