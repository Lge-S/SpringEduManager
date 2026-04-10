package com.untec.edumanager.controller;

import com.untec.edumanager.service.CursoService;
import com.untec.edumanager.service.EstudianteService;
import com.untec.edumanager.service.EvaluacionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador principal: maneja la página de login y el dashboard.
 *
 * @author UNTEC
 * @version 1.0.0
 */
@Controller
@RequiredArgsConstructor
public class HomeController {

    private final EstudianteService  estudianteService;
    private final CursoService       cursoService;
    private final EvaluacionService  evaluacionService;

    /** Página de inicio de sesión. */
    @GetMapping("/login")
    public String login() {
        return "auth/login";
    }

    /** Dashboard principal con estadísticas generales. */
    @GetMapping({"/", "/dashboard"})
    public String dashboard(Model model) {
        model.addAttribute("totalEstudiantes", estudianteService.contarActivos());
        model.addAttribute("totalCursos",      cursoService.contarActivos());
        model.addAttribute("totalNotas",       evaluacionService.totalNotas());
        model.addAttribute("cursos",           cursoService.listarActivos());
        model.addAttribute("estudiantes",      estudianteService.listarActivos());
        return "dashboard";
    }
}
