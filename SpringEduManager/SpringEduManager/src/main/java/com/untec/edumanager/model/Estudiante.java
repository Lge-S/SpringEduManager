package com.untec.edumanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA que representa a un estudiante del bootcamp.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Entity
@Table(name = "estudiante")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@ToString(exclude = {"inscripciones", "notas"})
public class Estudiante {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 80)
    @Column(nullable = false)
    private String nombre;

    @NotBlank(message = "El apellido es obligatorio")
    @Size(max = 80)
    @Column(nullable = false)
    private String apellido;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene formato válido")
    @Column(nullable = false, unique = true)
    private String email;

    @Size(max = 20)
    private String rut;

    @Column(nullable = false)
    private boolean activo = true;

    /** Relación con las inscripciones del estudiante. */
    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Inscripcion> inscripciones = new ArrayList<>();

    /** Notas obtenidas en evaluaciones. */
    @OneToMany(mappedBy = "estudiante", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Nota> notas = new ArrayList<>();

    /** Nombre completo calculado. */
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
}
