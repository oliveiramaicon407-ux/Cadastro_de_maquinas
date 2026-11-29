
package com.example.monitoramento_maquinas.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.monitoramento_maquinas.model.Producao;

@RestController
public class ProducaoController {

    private List<Producao> listaProducao = new ArrayList<>();

    // RF02 — Registrar dados de produção
    @PostMapping("/producao")
    public ResponseEntity<Producao> registrarProducao(
            @RequestBody Producao producao) {

        listaProducao.add(producao);

        return ResponseEntity.ok(producao);
    }

    // RF04 — Consultar dados de produção
    @GetMapping("/producao")
    public ResponseEntity<List<Producao>> listarProducao() {

        return ResponseEntity.ok(listaProducao);
    }
}
