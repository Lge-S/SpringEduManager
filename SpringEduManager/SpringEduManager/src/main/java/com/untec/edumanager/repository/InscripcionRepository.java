package com.untec.edumanager.repository;

import com.untec.edumanager.model.Inscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio JPA para {@link Inscripcion}.
 */
@Repository
public interface InscripcionRepository extends JpaRepository<Inscripcion, Long> {

    List<Inscripcion> findByCursoId(Long cursoId);

    List<Inscripcion> findByEstudianteId(Long estudianteId);

    Optional<Inscripcion> findByCursoIdAndEstudianteId(Long cursoId, Long estudianteId);

    boolean existsByCursoIdAndEstudianteId(Long cursoId, Long estudianteId);
}
