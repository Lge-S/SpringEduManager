package com.untec.edumanager.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Relación muchos-a-muchos entre {@link Estudiante} y {@link Curso}.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Entity
@Table(name = "inscripcion",
       uniqueConstraints = @UniqueConstraint(columnNames = {"curso_id", "estudiante_id"}))
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Inscripcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    @Column(name = "fecha_inscripcion", nullable = false)
    private LocalDate fechaInscripcion = LocalDate.now();
}
