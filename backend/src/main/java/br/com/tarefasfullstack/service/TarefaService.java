package br.com.tarefasfullstack.service;

import br.com.tarefasfullstack.dto.*;
import br.com.tarefasfullstack.exception.RecursoNaoEncontradoException;
import br.com.tarefasfullstack.model.*;
import br.com.tarefasfullstack.repository.TarefaRepository;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TarefaService {
  private final TarefaRepository repository;

  public TarefaService(TarefaRepository repository) {
    this.repository = repository;
  }

  @Transactional
  public TarefaResponse criar(TarefaRequest r) {
    return cv(repository.save(new Tarefa(r.titulo().trim(), desc(r.descricao()), r.status())));
  }

  @Transactional(readOnly = true)
  public List<TarefaResponse> listar(StatusTarefa status) {
    List<Tarefa> l =
        status == null
            ? repository.findAllByOrderByDataCriacaoDesc()
            : repository.findByStatusOrderByDataCriacaoDesc(status);
    return l.stream().map(this::cv).toList();
  }

  @Transactional(readOnly = true)
  public TarefaResponse buscar(Long id) {
    return cv(entidade(id));
  }

  @Transactional
  public TarefaResponse atualizar(Long id, TarefaRequest r) {
    Tarefa t = entidade(id);
    t.atualizar(r.titulo().trim(), desc(r.descricao()), r.status());
    return cv(t);
  }

  @Transactional
  public void remover(Long id) {
    repository.delete(entidade(id));
  }

  private Tarefa entidade(Long id) {
    return repository
        .findById(id)
        .orElseThrow(() -> new RecursoNaoEncontradoException("Tarefa não encontrada"));
  }

  private String desc(String d) {
    return d == null || d.isBlank() ? null : d.trim();
  }

  private TarefaResponse cv(Tarefa t) {
    return new TarefaResponse(
        t.getId(), t.getTitulo(), t.getDescricao(), t.getStatus(), t.getDataCriacao());
  }
}
