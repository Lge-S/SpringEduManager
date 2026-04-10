package com.untec.edumanager.repository;

import com.untec.edumanager.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// ═══════════════════════════════════════════════════════
//  EstudianteRepository
// ═══════════════════════════════════════════════════════

/**
 * Repositorio JPA para la entidad {@link Estudiante}.
 * Extiende {@link JpaRepository} para obtener operaciones CRUD automáticas.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    /** Busca un estudiante por email. */
    Optional<Estudiante> findByEmail(String email);

    /** Lista estudiantes activos, ordenados por apellido. */
    List<Estudiante> findByActivoTrueOrderByApellidoAscNombreAsc();

    /** Búsqueda por nombre o apellido (case-insensitive). */
    @Query("SELECT e FROM Estudiante e WHERE " +
           "LOWER(e.nombre) LIKE LOWER(CONCAT('%',:texto,'%')) OR " +
           "LOWER(e.apellido) LIKE LOWER(CONCAT('%',:texto,'%'))")
    List<Estudiante> buscarPorNombre(@Param("texto") String texto);

    boolean existsByEmail(String email);
}
