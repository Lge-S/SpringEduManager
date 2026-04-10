package com.untec.edumanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

/**
 * Nota obtenida por un estudiante en una evaluación específica.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Entity
@Table(name = "nota")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluacion_id", nullable = false)
    private Evaluacion evaluacion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estudiante_id", nullable = false)
    private Estudiante estudiante;

    @DecimalMin("0.0") @DecimalMax("1000.0")
    @Column(nullable = false)
    private double nota;

    @Column(nullable = false)
    private LocalDate fecha = LocalDate.now();

    /** Calcula el porcentaje respecto al puntaje máximo de la evaluación. */
    public double getPorcentaje() {
        if (evaluacion == null || evaluacion.getPuntajeMaximo() == 0) return 0;
        return (nota / evaluacion.getPuntajeMaximo()) * 100;
    }
}
