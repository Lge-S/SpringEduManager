package com.untec.edumanager.service;

import com.untec.edumanager.model.Estudiante;
import com.untec.edumanager.repository.EstudianteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Servicio con la lógica de negocio para la gestión de {@link Estudiante}.
 * Aplica el principio de responsabilidad única: orquesta operaciones
 * entre el controlador y el repositorio.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    /** Retorna todos los estudiantes activos ordenados por apellido. */
    public List<Estudiante> listarActivos() {
        return estudianteRepository.findByActivoTrueOrderByApellidoAscNombreAsc();
    }

    /** Retorna todos los estudiantes (incluidos inactivos). */
    public List<Estudiante> listarTodos() {
        return estudianteRepository.findAll();
    }

    /** Busca un estudiante por ID o lanza excepción. */
    public Estudiante buscarPorId(Long id) {
        return estudianteRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Estudiante no encontrado: " + id));
    }

    /** Búsqueda por nombre o apellido. */
    public List<Estudiante> buscarPorNombre(String texto) {
        return estudianteRepository.buscarPorNombre(texto);
    }

    /** Guarda un nuevo estudiante verificando que el email no exista. */
    @Transactional
    public Estudiante guardar(Estudiante estudiante) {
        if (estudiante.getId() == null && estudianteRepository.existsByEmail(estudiante.getEmail())) {
            throw new IllegalArgumentException("Ya existe un estudiante con el email: " + estudiante.getEmail());
        }
        return estudianteRepository.save(estudiante);
    }

    /** Actualiza un estudiante existente. */
    @Transactional
    public Estudiante actualizar(Long id, Estudiante datos) {
        Estudiante existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setApellido(datos.getApellido());
        existente.setEmail(datos.getEmail());
        existente.setRut(datos.getRut());
        return estudianteRepository.save(existente);
    }

    /** Desactiva (soft-delete) un estudiante. */
    @Transactional
    public void desactivar(Long id) {
        Estudiante e = buscarPorId(id);
        e.setActivo(false);
        estudianteRepository.save(e);
    }

    /** Elimina un estudiante definitivamente. */
    @Transactional
    public void eliminar(Long id) {
        estudianteRepository.deleteById(id);
    }

    public long contarActivos() {
        return estudianteRepository.findByActivoTrueOrderByApellidoAscNombreAsc().size();
    }
}
