package com.untec.edumanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA que representa un curso del bootcamp.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Entity
@Table(name = "curso")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@ToString(exclude = {"inscripciones", "evaluaciones"})
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del curso es obligatorio")
    @Size(max = 150)
    @Column(nullable = false)
    private String nombre;

    @Size(max = 500)
    private String descripcion;

    @Min(value = 1, message = "Los créditos deben ser al menos 1")
    @Max(value = 10)
    @Column(nullable = false)
    private int creditos = 3;

    @Column(nullable = false)
    private boolean activo = true;

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Inscripcion> inscripciones = new ArrayList<>();

    @OneToMany(mappedBy = "curso", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Evaluacion> evaluaciones = new ArrayList<>();

    /** Retorna la cantidad de estudiantes inscritos. */
    public int getTotalInscritos() {
        return inscripciones.size();
    }
}
