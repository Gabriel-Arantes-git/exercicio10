package com.exercicios.exercicio10.service;

import com.exercicios.exercicio10.entity.Tarefa;
import com.exercicios.exercicio10.repository.TarefaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TarefaService {

    private final TarefaRepository tarefaRepository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.tarefaRepository = tarefaRepository;
    }

    public Tarefa getById(Long id) {
        return tarefaRepository.findById(id).orElseThrow(()-> new RuntimeException("Tarefa nao encontrado"));
    }

    public List<Tarefa> getAll(){
        return tarefaRepository.findAll();
    }

    public Tarefa save(Tarefa Tarefa){
        return tarefaRepository.save(Tarefa);
    }

    public void deleteById(Long id){
        tarefaRepository.deleteById(id);
    }


}
