package br.com.tarefasfullstack.controller;

import br.com.tarefasfullstack.dto.*;
import br.com.tarefasfullstack.model.StatusTarefa;
import br.com.tarefasfullstack.service.TarefaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = {"http://localhost:5500", "http://127.0.0.1:5500"})
@Validated
@RestController
@RequestMapping("/tarefas")
public class TarefaController {
  private final TarefaService service;

  public TarefaController(TarefaService service) {
    this.service = service;
  }

  @PostMapping
  public ResponseEntity<TarefaResponse> criar(@Valid @RequestBody TarefaRequest r) {
    TarefaResponse t = service.criar(r);
    return ResponseEntity.created(URI.create("/tarefas/" + t.id())).body(t);
  }

  @GetMapping
  public List<TarefaResponse> listar(@RequestParam(required = false) StatusTarefa status) {
    return service.listar(status);
  }

  @GetMapping("/{id}")
  public TarefaResponse buscar(@PathVariable @Positive Long id) {
    return service.buscar(id);
  }

  @PutMapping("/{id}")
  public TarefaResponse atualizar(
      @PathVariable @Positive Long id, @Valid @RequestBody TarefaRequest r) {
    return service.atualizar(id, r);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> remover(@PathVariable @Positive Long id) {
    service.remover(id);
    return ResponseEntity.noContent().build();
  }
}
