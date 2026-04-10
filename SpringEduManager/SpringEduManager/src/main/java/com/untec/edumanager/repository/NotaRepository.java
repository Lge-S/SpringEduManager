package com.untec.edumanager.repository;

import com.untec.edumanager.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.OptionalDouble;

/**
 * Repositorio JPA para {@link Nota}.
 */
@Repository
public interface NotaRepository extends JpaRepository<Nota, Long> {

    List<Nota> findByEstudianteId(Long estudianteId);

    List<Nota> findByEvaluacionId(Long evaluacionId);

    @Query("SELECT AVG(n.nota) FROM Nota n WHERE n.evaluacion.id = :evalId")
    Double promedioByEvaluacion(@Param("evalId") Long evaluacionId);

    @Query("SELECT AVG(n.nota) FROM Nota n WHERE n.estudiante.id = :estId")
    Double promedioByEstudiante(@Param("estId") Long estudianteId);
}
