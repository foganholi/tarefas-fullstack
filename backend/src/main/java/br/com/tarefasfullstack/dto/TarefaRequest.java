package br.com.tarefasfullstack.dto;

import br.com.tarefasfullstack.model.StatusTarefa;
import jakarta.validation.constraints.*;

public record TarefaRequest(
    @NotBlank @Size(max = 140) String titulo,
    @Size(max = 800) String descricao,
    @NotNull StatusTarefa status) {}
