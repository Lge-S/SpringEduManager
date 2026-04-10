package com.untec.edumanager.controller;

import com.untec.edumanager.model.Estudiante;
import com.untec.edumanager.service.EstudianteService;
import com.untec.edumanager.service.EvaluacionService;
import com.untec.edumanager.service.CursoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador MVC para la gestión de estudiantes.
 * Usa {@link PreAuthorize} para proteger operaciones de escritura (Lección 4).
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Controller
@RequestMapping("/estudiantes")
@RequiredArgsConstructor
public class EstudianteController {

    private final EstudianteService  estudianteService;
    private final EvaluacionService  evaluacionService;
    private final CursoService       cursoService;

    /** Lista todos los estudiantes activos. */
    @GetMapping
    public String listar(Model model,
                         @RequestParam(required = false) String buscar) {
        if (buscar != null && !buscar.isBlank()) {
            model.addAttribute("estudiantes", estudianteService.buscarPorNombre(buscar));
            model.addAttribute("buscar", buscar);
        } else {
            model.addAttribute("estudiantes", estudianteService.listarActivos());
        }
        return "estudiantes/lista";
    }

    /** Muestra el perfil completo de un estudiante con sus notas. */
    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        Estudiante e = estudianteService.buscarPorId(id);
        model.addAttribute("estudiante",  e);
        model.addAttribute("notas",       evaluacionService.notasDeEstudiante(id));
        model.addAttribute("promedio",    evaluacionService.promedioEstudiante(id));
        model.addAttribute("inscripciones", cursoService.cursosDeEstudiante(id));
        return "estudiantes/detalle";
    }

    /** Formulario para nuevo estudiante (solo ADMIN). */
    @GetMapping("/nuevo")
    @PreAuthorize("hasRole('ADMIN')")
    public String formNuevo(Model model) {
        model.addAttribute("estudiante", new Estudiante());
        model.addAttribute("modoEdicion", false);
        return "estudiantes/formulario";
    }

    /** Formulario para editar estudiante existente (solo ADMIN). */
    @GetMapping("/{id}/editar")
    @PreAuthorize("hasRole('ADMIN')")
    public String formEditar(@PathVariable Long id, Model model) {
        model.addAttribute("estudiante", estudianteService.buscarPorId(id));
        model.addAttribute("modoEdicion", true);
        return "estudiantes/formulario";
    }

    /** Procesa el guardado de un estudiante nuevo o editado. */
    @PostMapping("/guardar")
    @PreAuthorize("hasRole('ADMIN')")
    public String guardar(@Valid @ModelAttribute("estudiante") Estudiante estudiante,
                          BindingResult result,
                          Model model,
                          RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", estudiante.getId() != null);
            return "estudiantes/formulario";
        }
        try {
            if (estudiante.getId() != null) {
                estudianteService.actualizar(estudiante.getId(), estudiante);
                ra.addFlashAttribute("mensaje", "Estudiante actualizado correctamente.");
            } else {
                estudianteService.guardar(estudiante);
                ra.addFlashAttribute("mensaje", "Estudiante registrado correctamente.");
            }
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("modoEdicion", estudiante.getId() != null);
            return "estudiantes/formulario";
        }
        return "redirect:/estudiantes";
    }

    /** Desactiva (soft-delete) un estudiante. */
    @PostMapping("/{id}/eliminar")
    @PreAuthorize("hasRole('ADMIN')")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        estudianteService.desactivar(id);
        ra.addFlashAttribute("mensaje", "Estudiante desactivado.");
        return "redirect:/estudiantes";
    }
}
