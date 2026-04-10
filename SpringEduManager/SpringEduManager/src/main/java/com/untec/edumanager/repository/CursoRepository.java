package com.untec.edumanager.repository;

import com.untec.edumanager.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// ── CursoRepository ────────────────────────────────────────────────────────

/**
 * Repositorio JPA para la entidad {@link Curso}.
 */
@Repository
public interface CursoRepository extends JpaRepository<Curso, Long> {

    List<Curso> findByActivoTrueOrderByNombreAsc();

    boolean existsByNombre(String nombre);
}
