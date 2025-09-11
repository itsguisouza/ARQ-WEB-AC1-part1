package com.example.ac1.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ac1.models.Curso;
import com.example.ac1.repositories.CursoRepository;

@RestController
@RequestMapping("/cursos")

public class CursoController {
    private CursoRepository cursoRepository;

    @PostMapping("inserir")
    public String inserir(@RequestBody Curso curso) {
        cursoRepository.inserir(curso);
        return "Curso inserido com sucesso!";
    }

    @GetMapping("mostrarTodos")
    public List<Curso> mostrarTodos() {
        return cursoRepository.selecionarTodos();
    }
}