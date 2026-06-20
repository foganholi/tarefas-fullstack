package br.com.tarefasfullstack.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Tarefa {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable = false, length = 140)
  private String titulo;

  @Column(length = 800)
  private String descricao;

  @Enumerated(EnumType.STRING)
  @Column(nullable = false, length = 30)
  private StatusTarefa status;

  @Column(nullable = false, updatable = false)
  private LocalDateTime dataCriacao;

  protected Tarefa() {}

  public Tarefa(String titulo, String descricao, StatusTarefa status) {
    this.titulo = titulo;
    this.descricao = descricao;
    this.status = status;
  }

  @PrePersist
  void criarData() {
    dataCriacao = LocalDateTime.now();
  }

  public void atualizar(String titulo, String descricao, StatusTarefa status) {
    this.titulo = titulo;
    this.descricao = descricao;
    this.status = status;
  }

  public Long getId() {
    return id;
  }

  public String getTitulo() {
    return titulo;
  }

  public String getDescricao() {
    return descricao;
  }

  public StatusTarefa getStatus() {
    return status;
  }

  public LocalDateTime getDataCriacao() {
    return dataCriacao;
  }
}
