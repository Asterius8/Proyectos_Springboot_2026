package com.example.Proyecto_ABCC_MySQL.controllers;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.example.Proyecto_ABCC_MySQL.models.UsuarioModel;
import com.example.Proyecto_ABCC_MySQL.repositories.UsuarioRepository;

@Controller
public class LoginController {

    private final UsuarioRepository repo;

    public LoginController(UsuarioRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/")
    public String root() {
        return "login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String validar(
            @RequestParam String usuario,
            @RequestParam String password,
            Model model) {

        Optional<UsuarioModel> user = repo.findByUsuario(usuario);

        if (user.isPresent()
                && user.get().getPassword().equals(password)) {

            return "redirect:/home";
        }

        model.addAttribute("error", "Usuario o contraseña incorrectos");
        return "login";
    }
}