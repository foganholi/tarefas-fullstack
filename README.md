# Tarefas Full Stack

Aplicação web para criação, edição, conclusão, filtragem e remoção de tarefas.

## Tecnologias

Backend:

- Java 17, Spring Boot 3.5 e Maven
- Spring Web, Spring Data JPA, Bean Validation e H2

Frontend:

- HTML, CSS e JavaScript
- Fetch API

## Estrutura

```text
tarefas-fullstack/
├── backend/
│   ├── pom.xml
│   └── src/
└── frontend/
    ├── index.html
    ├── styles.css
    └── app.js
```

## Como executar

Backend:

```bash
cd backend
mvn spring-boot:run
```

O backend usa `http://localhost:8085` e carrega tarefas de exemplo.

Frontend, em outro terminal:

```bash
cd frontend
python -m http.server 5500
```

Abra `http://localhost:5500`.

O backend aceita requisições do frontend servido em `localhost:5500` ou `127.0.0.1:5500`.

## API

| Método | Rota | Descrição |
|---|---|---|
| POST | `/tarefas` | Cria uma tarefa |
| GET | `/tarefas` | Lista tarefas, com filtro opcional `status` |
| GET | `/tarefas/{id}` | Busca uma tarefa |
| PUT | `/tarefas/{id}` | Atualiza dados ou status |
| DELETE | `/tarefas/{id}` | Remove uma tarefa |

```json
{
  "titulo": "Estudar Spring",
  "descricao": "Revisar consultas com JPA",
  "status": "PENDENTE"
}
```

```bash
curl "http://localhost:8085/tarefas?status=PENDENTE"
```

## Testes do backend

```bash
cd backend
mvn clean test
```
