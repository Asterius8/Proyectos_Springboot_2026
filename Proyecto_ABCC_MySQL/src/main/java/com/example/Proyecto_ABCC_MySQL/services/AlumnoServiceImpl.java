package com.example.Proyecto_ABCC_MySQL.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.Proyecto_ABCC_MySQL.models.AlumnoModel;
import com.example.Proyecto_ABCC_MySQL.repositories.AlumnoRepository;

@Service
public class AlumnoServiceImpl
implements AlumnoService{

private final AlumnoRepository repo;

public AlumnoServiceImpl(
AlumnoRepository repo){

this.repo=repo;

}

@Override
public List<AlumnoModel> listar(){

return repo.findAll();

}

@Override
public void guardar(
AlumnoModel alumno){

repo.save(alumno);

}

@Override
public AlumnoModel obtener(
Integer id){

return repo.findById(id)
.orElse(null);

}

@Override
public void eliminar(
Integer id){

repo.deleteById(id);

}

}