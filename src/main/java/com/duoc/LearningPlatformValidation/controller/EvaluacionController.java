package com.duoc.LearningPlatformValidation.controller;

import com.duoc.LearningPlatformValidation.model.Evaluacion;
import com.duoc.LearningPlatformValidation.service.EvaluacionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/evaluaciones")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    public EvaluacionController(EvaluacionService evaluacionService) {
        this.evaluacionService = evaluacionService;
    }

    @GetMapping
    public List<Evaluacion> obtenerTodas(){
        return evaluacionService.obtenerTodas();
    }

    @GetMapping("/curso/{cursoId}")
    public List<Evaluacion> obtenerPorCurso(@PathVariable Long cursoId){
        return evaluacionService.obtenerPorCurso(cursoId);
    }

    @PostMapping
    public Evaluacion crear(@RequestBody Evaluacion evaluacion){
        return evaluacionService.guardar(evaluacion);
    }

    @PutMapping("/{id}")
    public Evaluacion actualizar(@PathVariable Long id, @RequestBody Evaluacion evaluacion){
        return evaluacionService.actualizar(id, evaluacion);
    }
}
