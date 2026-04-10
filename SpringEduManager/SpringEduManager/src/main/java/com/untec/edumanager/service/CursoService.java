package com.untec.edumanager.service;

import com.untec.edumanager.model.Curso;
import com.untec.edumanager.model.Inscripcion;
import com.untec.edumanager.model.Estudiante;
import com.untec.edumanager.repository.CursoRepository;
import com.untec.edumanager.repository.EstudianteRepository;
import com.untec.edumanager.repository.InscripcionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio para la gestión de cursos e inscripciones.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CursoService {

    private final CursoRepository      cursoRepository;
    private final EstudianteRepository  estudianteRepository;
    private final InscripcionRepository inscripcionRepository;

    public List<Curso> listarActivos() {
        return cursoRepository.findByActivoTrueOrderByNombreAsc();
    }

    public List<Curso> listarTodos() {
        return cursoRepository.findAll();
    }

    public Curso buscarPorId(Long id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado: " + id));
    }

    @Transactional
    public Curso guardar(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Transactional
    public Curso actualizar(Long id, Curso datos) {
        Curso existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setCreditos(datos.getCreditos());
        return cursoRepository.save(existente);
    }

    @Transactional
    public void desactivar(Long id) {
        Curso c = buscarPorId(id);
        c.setActivo(false);
        cursoRepository.save(c);
    }

    @Transactional
    public void eliminar(Long id) {
        cursoRepository.deleteById(id);
    }

    /** Inscribe un estudiante en un curso; lanza excepción si ya está inscrito. */
    @Transactional
    public Inscripcion inscribir(Long cursoId, Long estudianteId) {
        if (inscripcionRepository.existsByCursoIdAndEstudianteId(cursoId, estudianteId)) {
            throw new IllegalStateException("El estudiante ya está inscrito en este curso.");
        }
        Curso     curso     = buscarPorId(cursoId);
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado: " + estudianteId));
        Inscripcion ins = new Inscripcion();
        ins.setCurso(curso);
        ins.setEstudiante(estudiante);
        return inscripcionRepository.save(ins);
    }

    /** Retorna los estudiantes inscritos en un curso. */
    public List<Inscripcion> inscripcionesDeCurso(Long cursoId) {
        return inscripcionRepository.findByCursoId(cursoId);
    }

    /** Retorna los cursos de un estudiante. */
    public List<Inscripcion> cursosDeEstudiante(Long estudianteId) {
        return inscripcionRepository.findByEstudianteId(estudianteId);
    }

    public long contarActivos() {
        return cursoRepository.findByActivoTrueOrderByNombreAsc().size();
    }
}
