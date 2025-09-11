package com.example.ac1.repositories;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.ac1.models.Aluno;

import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Repository
public class AlunoRepository {
    @Autowired
    private EntityManager entityManager;

    @Transactional
    public void inserir(Aluno aluno) {
        entityManager.persist(aluno);
    }

    @Transactional
    public Aluno editar(Aluno aluno) {
        aluno = entityManager.merge(aluno);
        return aluno;
    }

    @Transactional
    public Aluno excluir(Aluno aluno) {
        aluno = entityManager.merge(aluno);
        return aluno;
    }

    public List<Aluno> selecionarTodos() {
        String jpql = "SELECT a FROM Aluno a";
        return entityManager.createQuery(
                jpql, Aluno.class).getResultList();
    }

    public List<Aluno> selecionarPorId(Long id) {
        String jpql = "SELECT a FROM Aluno c WHERE a.id LIKE :id";
        return entityManager.createQuery(jpql, Aluno.class)
                .setParameter("id", "%" + id + "%")
                .getResultList();
    }
}
