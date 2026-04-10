package com.untec.edumanager.service;

import com.untec.edumanager.model.Evaluacion;
import com.untec.edumanager.model.Nota;
import com.untec.edumanager.model.Estudiante;
import com.untec.edumanager.repository.EvaluacionRepository;
import com.untec.edumanager.repository.NotaRepository;
import com.untec.edumanager.repository.EstudianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio para la gestión de evaluaciones y notas.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EvaluacionService {

    private final EvaluacionRepository  evaluacionRepository;
    private final NotaRepository        notaRepository;
    private final EstudianteRepository  estudianteRepository;

    public List<Evaluacion> listarTodas() {
        return evaluacionRepository.findAll();
    }

    public List<Evaluacion> listarPorCurso(Long cursoId) {
        return evaluacionRepository.findByCursoId(cursoId);
    }

    public Evaluacion buscarPorId(Long id) {
        return evaluacionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Evaluación no encontrada: " + id));
    }

    @Transactional
    public Evaluacion guardar(Evaluacion evaluacion) {
        return evaluacionRepository.save(evaluacion);
    }

    @Transactional
    public void eliminar(Long id) {
        evaluacionRepository.deleteById(id);
    }

    /** Registra o actualiza la nota de un estudiante en una evaluación. */
    @Transactional
    public Nota registrarNota(Long evaluacionId, Long estudianteId, double valorNota) {
        Evaluacion evaluacion = buscarPorId(evaluacionId);
        Estudiante estudiante = estudianteRepository.findById(estudianteId)
                .orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado: " + estudianteId));

        // Buscar nota existente o crear nueva
        List<Nota> notas = notaRepository.findByEvaluacionId(evaluacionId);
        Nota nota = notas.stream()
                .filter(n -> n.getEstudiante().getId().equals(estudianteId))
                .findFirst()
                .orElse(new Nota());

        nota.setEvaluacion(evaluacion);
        nota.setEstudiante(estudiante);
        nota.setNota(valorNota);
        return notaRepository.save(nota);
    }

    public List<Nota> notasDeEstudiante(Long estudianteId) {
        return notaRepository.findByEstudianteId(estudianteId);
    }

    public List<Nota> notasDeEvaluacion(Long evaluacionId) {
        return notaRepository.findByEvaluacionId(evaluacionId);
    }

    public Double promedioEstudiante(Long estudianteId) {
        Double avg = notaRepository.promedioByEstudiante(estudianteId);
        return avg != null ? Math.round(avg * 10.0) / 10.0 : 0.0;
    }

    public long totalNotas() {
        return notaRepository.count();
    }
}
