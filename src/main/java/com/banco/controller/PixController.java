package com.banco.controller;

import com.banco.dto.ChavePixDTO;
import com.banco.dto.PixDTO;
import com.banco.dto.TransacaoDTO;
import com.banco.service.PixService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/pix")
public class PixController {

    private final PixService pixService;

    @Autowired
    public PixController(PixService pixService) {
        this.pixService = pixService;
    }

    @PostMapping("/chaves")
    public ResponseEntity<ChavePixDTO> cadastrarChave(@Valid @RequestBody ChavePixDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pixService.cadastrarChave(dto));
    }

    @GetMapping("/chaves/conta/{contaId}")
    public ResponseEntity<List<ChavePixDTO>> listarChaves(@PathVariable Long contaId) {
        return ResponseEntity.ok(pixService.listarChaves(contaId));
    }

    @GetMapping("/chaves/consulta/{chave}")
    public ResponseEntity<ChavePixDTO> consultarChave(@PathVariable String chave) {
        return ResponseEntity.ok(pixService.consultarChave(chave));
    }

    @DeleteMapping("/chaves/{id}")
    public ResponseEntity<Void> removerChave(@PathVariable Long id) {
        pixService.removerChave(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/pagamento")
    public ResponseEntity<TransacaoDTO> pagar(@Valid @RequestBody PixDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pixService.pagar(dto));
    }
}
