package com.untec.edumanager.controller.rest;

import com.untec.edumanager.model.Estudiante;
import com.untec.edumanager.service.EstudianteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller que expone el CRUD de estudiantes como API JSON.
 * Todos los endpoints están protegidos por JWT (Lección 5).
 *
 * @author UNTEC
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/estudiantes")
@RequiredArgsConstructor
public class EstudianteRestController {

    private final EstudianteService estudianteService;

    /** GET /api/estudiantes — lista todos los estudiantes activos */
    @GetMapping
    public List<Estudiante> listar() {
        return estudianteService.listarActivos();
    }

    /** GET /api/estudiantes/{id} — obtiene un estudiante por ID */
    @GetMapping("/{id}")
    public ResponseEntity<Estudiante> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(estudianteService.buscarPorId(id));
    }

    /** POST /api/estudiantes — crea un nuevo estudiante (solo ADMIN) */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Estudiante> crear(@Valid @RequestBody Estudiante estudiante) {
        return ResponseEntity.status(201).body(estudianteService.guardar(estudiante));
    }

    /** PUT /api/estudiantes/{id} — actualiza un estudiante (solo ADMIN) */
    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Estudiante> actualizar(@PathVariable Long id,
                                                  @Valid @RequestBody Estudiante datos) {
        return ResponseEntity.ok(estudianteService.actualizar(id, datos));
    }

    /** DELETE /api/estudiantes/{id} — desactiva un estudiante (solo ADMIN) */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        estudianteService.desactivar(id);
        return ResponseEntity.noContent().build();
    }
}
