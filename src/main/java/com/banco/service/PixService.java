package com.banco.service;

import com.banco.dto.ChavePixDTO;
import com.banco.dto.PixDTO;
import com.banco.dto.TransacaoDTO;
import com.banco.exception.BusinessException;
import com.banco.exception.ResourceNotFoundException;
import com.banco.model.ChavePix;
import com.banco.model.Conta;
import com.banco.model.Transacao;
import com.banco.model.enums.TipoChavePix;
import com.banco.model.enums.TipoTransacao;
import com.banco.repository.ChavePixRepository;
import com.banco.repository.ContaRepository;
import com.banco.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Service
public class PixService {

    private final ChavePixRepository chavePixRepository;
    private final ContaService contaService;
    private final ContaRepository contaRepository;
    private final TransacaoRepository transacaoRepository;

    @Autowired
    public PixService(ChavePixRepository chavePixRepository, ContaService contaService,
                      ContaRepository contaRepository, TransacaoRepository transacaoRepository) {
        this.chavePixRepository = chavePixRepository;
        this.contaService = contaService;
        this.contaRepository = contaRepository;
        this.transacaoRepository = transacaoRepository;
    }

    public ChavePixDTO cadastrarChave(ChavePixDTO dto) {
        Conta conta = contaService.buscarConta(dto.getContaId());

        if (chavePixRepository.existsByChave(dto.getChave())) {
            throw new BusinessException("Chave Pix j\u00e1 cadastrada: " + dto.getChave());
        }

        if (dto.getTipoChave() == TipoChavePix.CPF) {
            String cpfLimpo = dto.getChave().replaceAll("\\D", "");
            if (cpfLimpo.length() != 11) {
                throw new BusinessException("CPF deve ter 11 d\u00edgitos");
            }
            dto.setChave(cpfLimpo);
        }

        if (dto.getTipoChave() == TipoChavePix.ALEATORIA) {
            dto.setChave(UUID.randomUUID().toString());
        }

        ChavePix chavePix = new ChavePix();
        chavePix.setTipoChave(dto.getTipoChave());
        chavePix.setChave(dto.getChave());
        chavePix.setConta(conta);
        chavePix = chavePixRepository.save(chavePix);

        return toDTO(chavePix);
    }

    public List<ChavePixDTO> listarChaves(Long contaId) {
        return chavePixRepository.findByContaId(contaId).stream().map(this::toDTO).toList();
    }

    public void removerChave(Long id) {
        ChavePix chavePix = chavePixRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chave Pix n\u00e3o encontrada: " + id));
        chavePixRepository.delete(chavePix);
    }

    public ChavePixDTO consultarChave(String chave) {
        ChavePix chavePix = chavePixRepository.findByChave(chave)
                .orElseThrow(() -> new ResourceNotFoundException("Chave Pix n\u00e3o encontrada: " + chave));
        return toDTO(chavePix);
    }

    @Transactional
    public TransacaoDTO pagar(PixDTO dto) {
        if (dto.getValor().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Valor deve ser positivo");
        }

        ChavePix chaveDestino = chavePixRepository.findByChave(dto.getChave())
                .orElseThrow(() -> new ResourceNotFoundException("Chave Pix destino n\u00e3o encontrada: " + dto.getChave()));

        Conta origem = contaService.buscarConta(dto.getContaId());
        Conta destino = chaveDestino.getConta();

        if (origem.getId().equals(destino.getId())) {
            throw new BusinessException("N\u00e3o pode enviar Pix para a pr\u00f3pria conta");
        }

        if (origem.getSaldo().compareTo(dto.getValor()) < 0) {
            throw new BusinessException("Saldo insuficiente");
        }

        origem.setSaldo(origem.getSaldo().subtract(dto.getValor()));
        destino.setSaldo(destino.getSaldo().add(dto.getValor()));
        contaRepository.save(origem);
        contaRepository.save(destino);

        String descricao = dto.getDescricao() != null ? dto.getDescricao() : "Pix de R$ " + dto.getValor();

        Transacao transacao = new Transacao();
        transacao.setTipo(TipoTransacao.PIX);
        transacao.setValor(dto.getValor());
        transacao.setContaOrigem(origem);
        transacao.setContaDestino(destino);
        transacao.setDescricao(descricao);
        transacao = transacaoRepository.save(transacao);

        TransacaoDTO response = new TransacaoDTO();
        response.setId(transacao.getId());
        response.setTipo(transacao.getTipo());
        response.setValor(transacao.getValor());
        response.setDescricao(transacao.getDescricao());
        response.setDataHora(transacao.getDataHora());
        response.setContaOrigemId(origem.getId());
        response.setNumeroContaOrigem(origem.getNumero());
        response.setContaDestinoId(destino.getId());
        response.setNumeroContaDestino(destino.getNumero());
        response.setTipoLabel("PIX");
        return response;
    }

    private ChavePixDTO toDTO(ChavePix chavePix) {
        ChavePixDTO dto = new ChavePixDTO();
        dto.setId(chavePix.getId());
        dto.setTipoChave(chavePix.getTipoChave());
        dto.setChave(chavePix.getChave());
        dto.setContaId(chavePix.getConta().getId());
        dto.setNumeroConta(chavePix.getConta().getNumero());
        dto.setTitularNome(chavePix.getConta().getCliente().getNome());
        dto.setDataCadastro(chavePix.getDataCadastro());
        dto.setAtiva(chavePix.getAtiva());
        return dto;
    }
}
