package com.banco.controller;

import com.banco.dto.ContaDTO;
import com.banco.dto.TransacaoDTO;
import com.banco.service.ContaService;
import com.banco.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/contas")
public class ContaController {

    private final ContaService contaService;
    private final TransacaoService transacaoService;

    @Autowired
    public ContaController(ContaService contaService, TransacaoService transacaoService) {
        this.contaService = contaService;
        this.transacaoService = transacaoService;
    }

    @PostMapping
    public ResponseEntity<ContaDTO> criar(@Valid @RequestBody ContaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contaService.criar(dto));
    }

    @GetMapping
    public ResponseEntity<List<ContaDTO>> listarTodas() {
        return ResponseEntity.ok(contaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContaDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(contaService.buscarPorId(id));
    }

    @GetMapping("/numero/{numero}")
    public ResponseEntity<ContaDTO> buscarPorNumero(@PathVariable String numero) {
        return ResponseEntity.ok(contaService.buscarPorNumero(numero));
    }

    @GetMapping("/gerar-numero")
    public ResponseEntity<Map<String, String>> gerarNumero() {
        return ResponseEntity.ok(Map.of("numero", contaService.gerarNumeroConta()));
    }

    @PatchMapping("/{id}/ativar")
    public ResponseEntity<ContaDTO> ativar(@PathVariable Long id) {
        return ResponseEntity.ok(contaService.ativar(id));
    }

    @PatchMapping("/{id}/desativar")
    public ResponseEntity<ContaDTO> desativar(@PathVariable Long id) {
        return ResponseEntity.ok(contaService.desativar(id));
    }

    @GetMapping("/{id}/extrato")
    public ResponseEntity<List<TransacaoDTO>> extrato(@PathVariable Long id) {
        return ResponseEntity.ok(transacaoService.extrato(id));
    }
}
