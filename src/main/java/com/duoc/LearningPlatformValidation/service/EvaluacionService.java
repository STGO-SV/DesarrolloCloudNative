package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.model.Evaluacion;
import com.duoc.LearningPlatformValidation.repository.EvaluacionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;

    public EvaluacionService(EvaluacionRepository evaluacionRepository) {
        this.evaluacionRepository = evaluacionRepository;
    }

    public List<Evaluacion> obtenerTodas() {
        return evaluacionRepository.findAll();
    }

    public List<Evaluacion> obtenerPorCurso(Long cursoId) {
        return evaluacionRepository.findByCursoId(cursoId);
    }

    public Evaluacion guardar(Evaluacion evaluacion) {
        return evaluacionRepository.save(evaluacion);
    }

    public Evaluacion actualizar(Long id, Evaluacion evaluacionActualizada) {
        Evaluacion evaluacion = evaluacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evaluación no encontrada"));

        evaluacion.setCursoId(evaluacionActualizada.getCursoId());
        evaluacion.setNombre(evaluacionActualizada.getNombre());
        evaluacion.setPuntajeMaximo(evaluacionActualizada.getPuntajeMaximo());
        evaluacion.setFechaAplicacion(evaluacionActualizada.getFechaAplicacion());

        return evaluacionRepository.save(evaluacion);
    }
}