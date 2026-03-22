package com.exercicios.exercicio10.controller;

import com.exercicios.exercicio10.entity.Tarefa;
import com.exercicios.exercicio10.service.TarefaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaEndpoint {

    private final TarefaService tarefaService;

    public TarefaEndpoint(TarefaService tarefaService) {
        this.tarefaService = tarefaService;
    }

    @GetMapping
    public ResponseEntity<List<Tarefa>> getLivros(){
        return ResponseEntity.ok().body(tarefaService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> getLivroById(@PathVariable Long id){
        return ResponseEntity.ok().body(tarefaService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Tarefa> createLivro(@RequestBody Tarefa livro){
        return ResponseEntity.status(201).body(tarefaService.save(livro));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivroById(@PathVariable Long id){
        tarefaService.deleteById(id);
        return ResponseEntity.status(204).build();
    }
}
