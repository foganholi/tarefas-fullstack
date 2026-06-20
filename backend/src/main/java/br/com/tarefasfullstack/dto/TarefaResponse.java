package br.com.tarefasfullstack.dto;

import br.com.tarefasfullstack.model.StatusTarefa;
import java.time.LocalDateTime;

public record TarefaResponse(
    Long id, String titulo, String descricao, StatusTarefa status, LocalDateTime dataCriacao) {}
