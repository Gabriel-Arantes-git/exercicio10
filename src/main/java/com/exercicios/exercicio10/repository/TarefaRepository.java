package com.exercicios.exercicio10.repository;

import com.exercicios.exercicio10.entity.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
