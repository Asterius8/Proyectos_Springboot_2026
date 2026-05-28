package com.example.Proyecto_ABCC_MySQL.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Proyecto_ABCC_MySQL.models.AlumnoModel;
import com.example.Proyecto_ABCC_MySQL.services.AlumnoService;

@Controller
public class ListController {

    private final AlumnoService service;

    public ListController(
            AlumnoService service) {

        this.service = service;

    }

    @GetMapping("/home")
    public String inicio(
            Model model) {

        model.addAttribute(
                "alumnos",
                service.listar());

        return "list";

    }

    @GetMapping("/nuevoAlumno")
    public String nuevo(
            Model model) {

        model.addAttribute(
                "alumno",
                new AlumnoModel());

        return "form";

    }

    @PostMapping("/guardar")
    public String guardar(

            @ModelAttribute AlumnoModel alumno) {

        service.guardar(
                alumno);

        return "redirect:/home";

    }

    @GetMapping("/detalle/{id}")
    public String detalle(

            @PathVariable Integer id,

            Model model) {

        AlumnoModel alumno = service.obtener(id);

        model.addAttribute(
                "alumno",
                alumno);

        return "detalle";

    }

    @GetMapping("/editar/{id}")
    public String editar(

            @PathVariable Integer id,

            Model model) {

        AlumnoModel alumno = service.obtener(id);

        model.addAttribute(
                "alumno",
                alumno);

        return "form";

    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(

            @PathVariable Integer id) {

        service.eliminar(id);

        return "redirect:/home";
                
    }

}