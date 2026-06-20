package com.banco.controller;

import com.banco.dto.TransacaoDTO;
import com.banco.service.TransacaoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/transacoes")
public class TransacaoController {

    private final TransacaoService transacaoService;

    @Autowired
    public TransacaoController(TransacaoService transacaoService) {
        this.transacaoService = transacaoService;
    }

    @PostMapping("/saque")
    public ResponseEntity<TransacaoDTO> saque(@Valid @RequestBody Map<String, Object> body) {
        Long contaId = Long.valueOf(body.get("contaId").toString());
        BigDecimal valor = new BigDecimal(body.get("valor").toString());
        return ResponseEntity.status(HttpStatus.CREATED).body(transacaoService.saque(contaId, valor));
    }

    @PostMapping("/deposito")
    public ResponseEntity<TransacaoDTO> deposito(@Valid @RequestBody Map<String, Object> body) {
        Long contaId = Long.valueOf(body.get("contaId").toString());
        BigDecimal valor = new BigDecimal(body.get("valor").toString());
        return ResponseEntity.status(HttpStatus.CREATED).body(transacaoService.deposito(contaId, valor));
    }

    @PostMapping("/transferencia")
    public ResponseEntity<TransacaoDTO> transferencia(@Valid @RequestBody Map<String, Object> body) {
        Long contaOrigemId = Long.valueOf(body.get("contaOrigemId").toString());
        Long contaDestinoId = Long.valueOf(body.get("contaDestinoId").toString());
        BigDecimal valor = new BigDecimal(body.get("valor").toString());
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(transacaoService.transferencia(contaOrigemId, contaDestinoId, valor));
    }
}
