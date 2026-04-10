package com.untec.edumanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa una evaluación (tarea, examen, proyecto) perteneciente a un curso.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Entity
@Table(name = "evaluacion")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@ToString(exclude = "notas")
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200)
    @Column(nullable = false)
    private String titulo;

    @Size(max = 500)
    private String descripcion;

    @Min(1) @Max(1000)
    @Column(name = "puntaje_maximo", nullable = false)
    private double puntajeMaximo = 100.0;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;

    @OneToMany(mappedBy = "evaluacion", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Nota> notas = new ArrayList<>();
}
