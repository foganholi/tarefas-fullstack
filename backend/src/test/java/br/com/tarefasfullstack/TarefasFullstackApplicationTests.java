package br.com.tarefasfullstack;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
class TarefasFullstackApplicationTests {
  @Autowired MockMvc mvc;

  @Test
  void deveCriarEFiltrarTarefa() throws Exception {
    String json =
        """
        {
          "titulo": "Testar interface",
          "descricao": "Validar ações",
          "status": "PENDENTE"
        }
        """;
    mvc.perform(post("/tarefas").contentType(MediaType.APPLICATION_JSON).content(json))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.titulo").value("Testar interface"));
    mvc.perform(get("/tarefas").param("status", "PENDENTE"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$").isArray());
  }

  @Test
  void devePermitirOrigemDoFrontendEValidarDados() throws Exception {
    mvc.perform(get("/tarefas").header("Origin", "http://localhost:5500"))
        .andExpect(status().isOk())
        .andExpect(header().string("Access-Control-Allow-Origin", "http://localhost:5500"));

    mvc.perform(
            post("/tarefas")
                .contentType(MediaType.APPLICATION_JSON)
                .content("{\"titulo\":\" \",\"descricao\":\"Teste\",\"status\":\"PENDENTE\"}"))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.campos.titulo").exists());
  }
}
