package com.example.TrabalhoApiRest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.TrabalhoApiRest.model.Tarefa;

@Repository
public interface TarefaRepository extends JpaRepository <Tarefa, Long> {

}
