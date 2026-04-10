package com.untec.edumanager.controller;

import com.untec.edumanager.model.Curso;
import com.untec.edumanager.service.CursoService;
import com.untec.edumanager.service.EvaluacionService;
import com.untec.edumanager.service.EstudianteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Controlador MVC para la gestión de cursos.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Controller
@RequestMapping("/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CursoService      cursoService;
    private final EvaluacionService evaluacionService;
    private final EstudianteService estudianteService;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cursos", cursoService.listarActivos());
        return "cursos/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("curso",         cursoService.buscarPorId(id));
        model.addAttribute("inscripciones", cursoService.inscripcionesDeCurso(id));
        model.addAttribute("evaluaciones",  evaluacionService.listarPorCurso(id));
        return "cursos/detalle";
    }

    @GetMapping("/nuevo")
    @PreAuthorize("hasRole('ADMIN')")
    public String formNuevo(Model model) {
        model.addAttribute("curso", new Curso());
        model.addAttribute("modoEdicion", false);
        return "cursos/formulario";
    }

    @GetMapping("/{id}/editar")
    @PreAuthorize("hasRole('ADMIN')")
    public String formEditar(@PathVariable Long id, Model model) {
        model.addAttribute("curso", cursoService.buscarPorId(id));
        model.addAttribute("modoEdicion", true);
        return "cursos/formulario";
    }

    @PostMapping("/guardar")
    @PreAuthorize("hasRole('ADMIN')")
    public String guardar(@Valid @ModelAttribute("curso") Curso curso,
                          BindingResult result,
                          Model model,
                          RedirectAttributes ra) {
        if (result.hasErrors()) {
            model.addAttribute("modoEdicion", curso.getId() != null);
            return "cursos/formulario";
        }
        if (curso.getId() != null) {
            cursoService.actualizar(curso.getId(), curso);
            ra.addFlashAttribute("mensaje", "Curso actualizado.");
        } else {
            cursoService.guardar(curso);
            ra.addFlashAttribute("mensaje", "Curso creado correctamente.");
        }
        return "redirect:/cursos";
    }

    @PostMapping("/{id}/eliminar")
    @PreAuthorize("hasRole('ADMIN')")
    public String eliminar(@PathVariable Long id, RedirectAttributes ra) {
        cursoService.desactivar(id);
        ra.addFlashAttribute("mensaje", "Curso desactivado.");
        return "redirect:/cursos";
    }

    /** Inscribe un estudiante en el curso. */
    @PostMapping("/{id}/inscribir")
    @PreAuthorize("hasRole('ADMIN')")
    public String inscribir(@PathVariable Long id,
                            @RequestParam Long estudianteId,
                            RedirectAttributes ra) {
        try {
            cursoService.inscribir(id, estudianteId);
            ra.addFlashAttribute("mensaje", "Estudiante inscrito correctamente.");
        } catch (IllegalStateException e) {
            ra.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/cursos/" + id;
    }
}
