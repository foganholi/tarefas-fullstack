package br.com.tarefasfullstack.repository;

import br.com.tarefasfullstack.model.*;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> {
  List<Tarefa> findByStatusOrderByDataCriacaoDesc(StatusTarefa status);

  List<Tarefa> findAllByOrderByDataCriacaoDesc();
}
