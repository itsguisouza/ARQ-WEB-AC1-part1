package com.example.ac1;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.ac1.models.Aluno;
import com.example.ac1.models.Curso;
import com.example.ac1.repositories.AlunoRepository;
import com.example.ac1.repositories.CursoRepository;

@SpringBootApplication
public class Ac1Application {

	@Bean
	public CommandLineRunner init(
			@Autowired CursoRepository cursoRepository,
			@Autowired AlunoRepository alunoRepository) {
		return args -> {
			Curso ADS = new Curso(null, "ADS");
			cursoRepository.inserir(
					ADS);

			Curso Biomedicina = new Curso(null, "Biomedicina");
			cursoRepository.inserir(
					Biomedicina);

			List<Curso> listaCursos = cursoRepository.selecionarTodos();
			listaCursos.forEach(System.out::println);

			alunoRepository.inserir(
					new Aluno(null, "Guilherme", 2023, ADS));
			alunoRepository.inserir(
					new Aluno(null, "Gabriel", 2025, Biomedicina));
			List<Aluno> listaAlunos = alunoRepository.selecionarTodos();
			listaAlunos.forEach(System.out::println);
			;
		};
	};

	public static void main(String[] args) {
		SpringApplication.run(Ac1Application.class, args);
	}
};
