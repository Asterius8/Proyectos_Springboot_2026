package com.example.Proyecto_ABCC_MySQL.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Proyecto_ABCC_MySQL.models.UsuarioModel;

public interface UsuarioRepository
        extends JpaRepository<UsuarioModel, Integer> {

    Optional<UsuarioModel> findByUsuario(
            String usuario);

}