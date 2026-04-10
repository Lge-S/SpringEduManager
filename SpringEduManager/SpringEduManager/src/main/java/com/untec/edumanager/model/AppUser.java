package com.untec.edumanager.model;

import jakarta.persistence.*;
import lombok.*;

/**
 * Usuario del sistema para autenticación con Spring Security.
 * Almacena credenciales y rol de acceso.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Entity
@Table(name = "app_user")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String username;

    /** Contraseña codificada (BCrypt o {noop} para texto plano en demos). */
    @Column(nullable = false)
    private String password;

    /** Rol en formato Spring Security: ROLE_ADMIN o ROLE_USER. */
    @Column(nullable = false)
    private String role;

    @Column(nullable = false)
    private boolean enabled = true;
}
