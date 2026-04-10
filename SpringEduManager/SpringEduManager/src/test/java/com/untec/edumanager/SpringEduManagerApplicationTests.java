package com.untec.edumanager;

import com.untec.edumanager.model.Estudiante;
import com.untec.edumanager.repository.EstudianteRepository;
import com.untec.edumanager.service.EstudianteService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas de integración para SpringEduManager.
 * Usa la base de datos H2 embebida con datos del data.sql.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@SpringBootTest
@Transactional
@DisplayName("Pruebas de integración SpringEduManager")
class SpringEduManagerApplicationTests {

    @Autowired
    private EstudianteService estudianteService;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Test
    @DisplayName("El contexto de Spring carga correctamente")
    void contextLoads() {
        assertNotNull(estudianteService);
        assertNotNull(estudianteRepository);
    }

    @Test
    @DisplayName("Debe haber estudiantes cargados desde data.sql")
    void debeTenerEstudiantesIniciales() {
        var lista = estudianteService.listarActivos();
        assertFalse(lista.isEmpty(), "Debe haber al menos un estudiante activo");
        assertTrue(lista.size() >= 5, "Se esperan al menos 5 estudiantes iniciales");
    }

    @Test
    @DisplayName("Debe guardar y recuperar un nuevo estudiante")
    void debeGuardarEstudiante() {
        Estudiante e = new Estudiante();
        e.setNombre("Test");
        e.setApellido("Usuario");
        e.setEmail("test.nuevo@bootcamp.cl");

        Estudiante guardado = estudianteService.guardar(e);

        assertNotNull(guardado.getId());
        assertEquals("Test", guardado.getNombre());
        assertTrue(guardado.isActivo());
    }

    @Test
    @DisplayName("Debe rechazar email duplicado")
    void debeRechazarEmailDuplicado() {
        // 'maria@bootcamp.cl' ya existe en data.sql
        Estudiante duplicado = new Estudiante();
        duplicado.setNombre("Otro");
        duplicado.setApellido("Estudiante");
        duplicado.setEmail("maria@bootcamp.cl");

        assertThrows(IllegalArgumentException.class,
                () -> estudianteService.guardar(duplicado));
    }

    @Test
    @DisplayName("Debe desactivar un estudiante (soft-delete)")
    void debeDesactivarEstudiante() {
        Estudiante e = new Estudiante();
        e.setNombre("Para");
        e.setApellido("Borrar");
        e.setEmail("paraeliminar@bootcamp.cl");
        Estudiante guardado = estudianteService.guardar(e);

        estudianteService.desactivar(guardado.getId());

        Estudiante resultado = estudianteService.buscarPorId(guardado.getId());
        assertFalse(resultado.isActivo());
    }

    @Test
    @DisplayName("Buscar por nombre debe retornar coincidencias")
    void debeBuscarPorNombre() {
        var resultados = estudianteService.buscarPorNombre("mar");
        assertFalse(resultados.isEmpty(), "Debe encontrar 'María' con texto 'mar'");
    }
}
