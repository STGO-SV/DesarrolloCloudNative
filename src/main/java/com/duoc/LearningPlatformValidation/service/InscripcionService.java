package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.dto.CursoInscritoResponse;
import com.duoc.LearningPlatformValidation.dto.InscripcionRequest;
import com.duoc.LearningPlatformValidation.dto.InscripcionResponse;
import com.duoc.LearningPlatformValidation.model.Curso;
import com.duoc.LearningPlatformValidation.repository.CursoRepository;
import com.duoc.LearningPlatformValidation.model.Inscripcion;
import com.duoc.LearningPlatformValidation.repository.InscripcionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

@Service
public class InscripcionService {

    private final InscripcionRepository inscripcionRepository;
    private final CursoRepository cursoRepository;

    public InscripcionService(InscripcionRepository inscripcionRepository, CursoRepository cursoRepository) {
        this.inscripcionRepository = inscripcionRepository;
        this.cursoRepository = cursoRepository;
    }

    public List<Inscripcion> obtenerPorCurso(Long cursoId) {
        return inscripcionRepository.findByCursoId(cursoId);
    }

    public List<Inscripcion> obtenerPorEstudianteId(Long estudianteId) {
        return inscripcionRepository.findByEstudianteId(estudianteId);
    }

    public Inscripcion guardar(Inscripcion inscripcion) {
        return inscripcionRepository.save(inscripcion);
    }

    public InscripcionResponse inscribirCursos(InscripcionRequest request) {

        LocalDate fecha = LocalDate.now();

        List<CursoInscritoResponse> cursosInscritos = new ArrayList<>();
        int total = 0;

        for (Long cursoId : request.getCursosIds()) {
            Curso curso = cursoRepository.findById(cursoId)
                    .orElseThrow(() -> new RuntimeException("Curso no encontrado. ID: " + cursoId));

            if (!curso.isDisponible()) {
                throw new RuntimeException("El curso " + curso.getNombre() + " no se encuentra actualmente disponible.");
            }

            Inscripcion inscripcion = new Inscripcion();
            inscripcion.setEstudianteId(request.getEstudianteId());
            inscripcion.setCursoId(curso.getId());
            inscripcion.setFechaInscripcion(fecha);

            inscripcionRepository.save(inscripcion);

            int costo = curso.getCosto() != null ? curso.getCosto() : 0;

            cursosInscritos.add(new CursoInscritoResponse(
                    curso.getId(),
                    curso.getNombre(),
                    costo
            ));

            total += costo;
        }

        return new InscripcionResponse(
                request.getEstudianteId(),
                fecha,
                cursosInscritos,
                total
        );
    }

    public void eliminar(Long id) {
        inscripcionRepository.deleteById(id);
    }

}