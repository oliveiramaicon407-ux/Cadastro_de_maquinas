
package com.example.monitoramento_maquinas;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.ResponseEntity;

import com.example.monitoramento_maquinas.Controller.MaquinaController;
import com.example.monitoramento_maquinas.model.Maquina;

class MaquinaControllerTest {

    private MaquinaController controller;

    @BeforeEach
    void configurar() {
        controller = new MaquinaController();
    }

    @Test
    void deveCadastrarMaquina() {
        Maquina maquina = new Maquina(
                null, "Máquina CNC 01", "CNC", "Usinagem", "em operação"
        );

        ResponseEntity<Maquina> resposta =
                controller.cadastrarMaquina(maquina);

        assertEquals(200, resposta.getStatusCode().value());
        assertNotNull(resposta.getBody().getId());
        assertEquals("Máquina CNC 01", resposta.getBody().getNome());
    }

    @Test
    void deveListarMaquinas() {
        Maquina maquina = new Maquina(
                null, "Máquina CNC 01", "CNC", "Usinagem", "em operação"
        );

        controller.cadastrarMaquina(maquina);

        ResponseEntity<List<Maquina>> resposta =
                controller.listarMaquinas();

        assertEquals(200, resposta.getStatusCode().value());
        assertEquals(1, resposta.getBody().size());
    }

    @Test
    void deveBuscarMaquinaPorId() {
        Maquina maquina = new Maquina(
                null, "Máquina CNC 01", "CNC", "Usinagem", "em operação"
        );

        controller.cadastrarMaquina(maquina);

        ResponseEntity<Maquina> resposta = controller.buscarPorId(1L);

        assertEquals(200, resposta.getStatusCode().value());
        assertEquals("Máquina CNC 01", resposta.getBody().getNome());
    }

    @Test
    void deveAtualizarMaquina() {
        Maquina maquina = new Maquina(
                null, "Máquina CNC 01", "CNC", "Usinagem", "em operação"
        );

        controller.cadastrarMaquina(maquina);

        Maquina atualizada = new Maquina(
                null, "Máquina CNC Atualizada", "CNC",
                "Produção", "em manutenção"
        );

        ResponseEntity<Maquina> resposta =
                controller.atualizarMaquina(1L, atualizada);

        assertEquals(200, resposta.getStatusCode().value());
        assertEquals("Máquina CNC Atualizada",
                resposta.getBody().getNome());
    }

    @Test
    void deveExcluirMaquina() {
        Maquina maquina = new Maquina(
                null, "Máquina CNC 01", "CNC", "Usinagem", "em operação"
        );

        controller.cadastrarMaquina(maquina);

        ResponseEntity<Void> resposta = controller.excluirMaquina(1L);

        assertEquals(204, resposta.getStatusCode().value());
        assertTrue(controller.listarMaquinas().getBody().isEmpty());
    }

    @Test
    void deveRetornar404QuandoMaquinaNaoExistir() {

        ResponseEntity<Maquina> resposta =
                controller.buscarPorId(999L);

        assertEquals(404, resposta.getStatusCode().value());
        assertNull(resposta.getBody());
    }
}
