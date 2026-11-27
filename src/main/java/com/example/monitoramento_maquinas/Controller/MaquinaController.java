
package com.example.monitoramento_maquinas.Controller;

import com.example.monitoramento_maquinas.model.Maquina;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/")
public class MaquinaController {

    // Lista em memória
    private List<Maquina> listaMaquinas = new ArrayList<>();

    // Gerador automático de IDs
    private Long proximoId = 1L;

    @GetMapping
    public String home() {
        return "API de Monitoramento Industrial - CloudTech Solutions em Execução!";
    }

    // RF05 — Verificar status da aplicação
    @GetMapping("/status")
    public ResponseEntity<Map<String, String>> verificarStatus() {
        Map<String, String> resposta = new HashMap<>();
        resposta.put("status", "online");
        resposta.put("mensagem", "Aplicação de monitoramento em execução");
        return ResponseEntity.ok(resposta);
    }

    // RF01 — Cadastrar máquina
    @PostMapping("/maquinas/cadastro")
    public ResponseEntity<Maquina> cadastrarMaquina(@RequestBody Maquina maquina) {
        maquina.setId(proximoId++);
        listaMaquinas.add(maquina);
        return ResponseEntity.ok(maquina);
    }

    // RF03 — Consultar máquinas cadastradas
    @GetMapping("/maquinas")
    public ResponseEntity<List<Maquina>> listarMaquinas() {
        return ResponseEntity.ok(listaMaquinas);
    }

    // Consultar máquina pelo ID
    @GetMapping("/maquinas/{id}")
    public ResponseEntity<Maquina> buscarPorId(@PathVariable Long id) {
        return listaMaquinas.stream()
                .filter(maquina -> maquina.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Atualizar máquina
    @PutMapping("/maquinas/{id}")
    public ResponseEntity<Maquina> atualizarMaquina(
            @PathVariable Long id,
            @RequestBody Maquina dados) {

        for (Maquina maquina : listaMaquinas) {
            if (maquina.getId().equals(id)) {
                maquina.setNome(dados.getNome());
                maquina.setTipo(dados.getTipo());
                maquina.setSetor(dados.getSetor());
                maquina.setStatus(dados.getStatus());

                return ResponseEntity.ok(maquina);
            }
        }

        return ResponseEntity.notFound().build();
    }

    // Excluir máquina
    @DeleteMapping("/maquinas/{id}")
    public ResponseEntity<Void> excluirMaquina(@PathVariable Long id) {

        boolean removida = listaMaquinas.removeIf(
                maquina -> maquina.getId().equals(id)
        );

        if (removida) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }

    // Versão da aplicação
    @GetMapping("/versao")
    public String versao() {
        return "Versão da aplicação: 1.0.0";
    }
}
