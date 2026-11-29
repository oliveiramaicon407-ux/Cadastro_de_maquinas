package com.example.monitoramento_maquinas;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import static org.springframework.http.MediaType.APPLICATION_JSON;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.example.monitoramento_maquinas.Controller.ProducaoController;

@WebMvcTest(ProducaoController.class)
public class ProducaoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRegistrarDadosDeProducao() throws Exception {
        String json = """
                {
                    "maquinaId": 1,
                    "consumoKw": 12.5,
                    "horarioAcionamento": "08:30",
                    "pecasProduzidas": 150
                }
                """;

        mockMvc.perform(post("/producao")
                .contentType(APPLICATION_JSON)
                .content(json))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.maquinaId").value(1))
                .andExpect(jsonPath("$.consumoKw").value(12.5))
                .andExpect(jsonPath("$.horarioAcionamento").value("08:30"))
                .andExpect(jsonPath("$.pecasProduzidas").value(150));
    }

    @Test
    void deveConsultarDadosDeProducao() throws Exception {
        String json = """
                {
                    "maquinaId": 1,
                    "consumoKw": 12.5,
                    "horarioAcionamento": "08:30",
                    "pecasProduzidas": 150
                }
                """;

        mockMvc.perform(post("/producao")
                .contentType(APPLICATION_JSON)
                .content(json));

        mockMvc.perform(get("/producao"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].maquinaId").value(1))
                .andExpect(jsonPath("$[0].consumoKw").value(12.5))
                .andExpect(jsonPath("$[0].horarioAcionamento").value("08:30"))
                .andExpect(jsonPath("$[0].pecasProduzidas").value(150));
    }
    @Test
void deveRetornarListaVaziaQuandoNaoExistirProducao() throws Exception {

    mockMvc.perform(get("/producao"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isEmpty());
}
}