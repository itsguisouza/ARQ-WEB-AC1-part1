package com.example.ac1.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.ac1.models.Curso;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class CursoRepository {
    @Autowired
    private EntityManager entityManager;

    @Transactional
    public void inserir(Curso curso) {
        entityManager.persist(curso);
    }

    @Transactional
    public Curso editar(Curso curso) {
        curso = entityManager.merge(curso);
        return curso;
    }

    @Transactional
    public Curso excluir(Curso curso) {
        curso = entityManager.merge(curso);
        return curso;
    }

    public List<Curso> selecionarTodos() {
        String jpql = "SELECT c FROM Curso c";
        return entityManager.createQuery(
                jpql, Curso.class).getResultList();
    }

    public List<Curso> selecionarPorId(Long id) {
        String jpql = "SELECT c FROM Curso c WHERE c.id LIKE :id";
        return entityManager.createQuery(jpql, Curso.class)
                .setParameter("id", "%" + id + "%")
                .getResultList();
    }
}
