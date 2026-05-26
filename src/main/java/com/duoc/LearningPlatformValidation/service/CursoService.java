package com.duoc.LearningPlatformValidation.service;

import com.duoc.LearningPlatformValidation.dto.CursoDisponibleResponse;
import com.duoc.LearningPlatformValidation.exception.ReglaNegocioException;
import com.duoc.LearningPlatformValidation.model.Usuario;
import com.duoc.LearningPlatformValidation.repository.UsuarioRepository;
import com.duoc.LearningPlatformValidation.model.Curso;
import com.duoc.LearningPlatformValidation.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final UsuarioRepository usuarioRepository;

    private void validarProfesor(Long profesorId) {
        Usuario profesor = usuarioRepository.findById(profesorId)
                .orElseThrow(() -> new RuntimeException("Profesor no encontrado. ID: " + profesorId));

        if (profesor.getRol() == null || !"PROFESOR".equalsIgnoreCase(profesor.getRol().trim())) {
            throw new ReglaNegocioException("El usuario " + profesor.getNombre() + " no tiene rol de PROFESOR");
        }
    }
    public CursoService(CursoRepository cursoRepository, UsuarioRepository usuarioRepository) {
        this.cursoRepository = cursoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Curso> obtenerTodos() {
        return cursoRepository.findAll();
    }

    public Optional<Curso> obtenerPorId(Long id) {
        return cursoRepository.findById(id);
    }

    public Curso guardar(Curso curso) {
        validarProfesor(curso.getProfesorId());
        return cursoRepository.save(curso);
    }

    public Curso actualizar(Long id, Curso cursoActualizado) {
        Curso curso =cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso no encontrado"));

        validarProfesor(cursoActualizado.getProfesorId());

        curso.setNombre(cursoActualizado.getNombre());
        curso.setDescripcion(cursoActualizado.getDescripcion());
        curso.setProfesorId(cursoActualizado.getProfesorId());
        curso.setDuracionHoras(cursoActualizado.getDuracionHoras());
        curso.setCosto(cursoActualizado.getCosto());
        curso.setDisponible(cursoActualizado.isDisponible());

        return cursoRepository.save(curso);
    }

    public void eliminar(Long id) {
        cursoRepository.deleteById(id);
    }

    public List<CursoDisponibleResponse> obtenerDisponibles() {
        return cursoRepository.findByDisponibleTrue()
                .stream()
                .map(curso -> {
                    String nombreInstructor = usuarioRepository.findById(curso.getProfesorId())
                            .map(Usuario::getNombre)
                            .orElse("Instructor no encontrado.");

                    return new CursoDisponibleResponse(
                            curso.getId(),
                            curso.getNombre(),
                            curso.getDescripcion(),
                            nombreInstructor,
                            curso.getDuracionHoras(),
                            curso.getCosto()
                    );
                })
                .toList();
    }
}