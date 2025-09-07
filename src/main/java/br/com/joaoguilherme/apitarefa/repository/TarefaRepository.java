package br.com.joaoguilherme.apitarefa.repository;

import br.com.joaoguilherme.apitarefa.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
}
