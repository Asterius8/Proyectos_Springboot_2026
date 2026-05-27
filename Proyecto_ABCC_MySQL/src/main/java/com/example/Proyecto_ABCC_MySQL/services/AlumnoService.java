package com.example.Proyecto_ABCC_MySQL.services;

import java.util.List;

import com.example.Proyecto_ABCC_MySQL.models.AlumnoModel;

public interface AlumnoService {

    List<AlumnoModel> listar();

    void guardar(AlumnoModel alumno);

    AlumnoModel obtener(Integer id);

    void eliminar(Integer id);

}