package com.Jorge.practica_programada.controller;

import com.Jorge.practica_programada.domain.Curso;
import com.Jorge.practica_programada.service.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @GetMapping("")
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.listarCursos());
        return "cursos";
    }

    @GetMapping("/nuevo")
    public String nuevoCurso(Model model) {
        model.addAttribute("curso", new Curso());
        return "formCurso";
    }

    @PostMapping("/guardar")
    public String guardarCurso(Curso curso) {
        cursoService.guardar(curso);
        return "redirect:/cursos";
    }

    @GetMapping("/editar/{id}")
    public String editarCurso(@PathVariable Long id, Model model) {
        model.addAttribute("curso", cursoService.buscarPorId(id));
        return "formCurso";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarCurso(@PathVariable Long id) {
        cursoService.eliminar(id);
        return "redirect:/cursos";
    }
}