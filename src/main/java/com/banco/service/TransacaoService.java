package com.banco.service;

import com.banco.dto.TransacaoDTO;
import com.banco.exception.BusinessException;
import com.banco.model.Conta;
import com.banco.model.Transacao;
import com.banco.model.enums.TipoTransacao;
import com.banco.repository.ContaRepository;
import com.banco.repository.TransacaoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class TransacaoService {

    private final TransacaoRepository transacaoRepository;
    private final ContaService contaService;
    private final ContaRepository contaRepository;

    @Autowired
    public TransacaoService(TransacaoRepository transacaoRepository, ContaService contaService, ContaRepository contaRepository) {
        this.transacaoRepository = transacaoRepository;
        this.contaService = contaService;
        this.contaRepository = contaRepository;
    }

    @Transactional
    public TransacaoDTO saque(Long contaId, BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Valor deve ser positivo");
        }
        Conta conta = contaService.buscarConta(contaId);
        if (conta.getSaldo().compareTo(valor) < 0) {
            throw new BusinessException("Saldo insuficiente");
        }
        conta.setSaldo(conta.getSaldo().subtract(valor));
        contaRepository.save(conta);

        Transacao transacao = new Transacao();
        transacao.setTipo(TipoTransacao.SAQUE);
        transacao.setValor(valor);
        transacao.setContaOrigem(conta);
        transacao.setDescricao("Saque de R$ " + valor);
        transacao = transacaoRepository.save(transacao);
        return toDTO(transacao);
    }

    @Transactional
    public TransacaoDTO deposito(Long contaId, BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Valor deve ser positivo");
        }
        Conta conta = contaService.buscarConta(contaId);
        conta.setSaldo(conta.getSaldo().add(valor));
        contaRepository.save(conta);

        Transacao transacao = new Transacao();
        transacao.setTipo(TipoTransacao.DEPOSITO);
        transacao.setValor(valor);
        transacao.setContaOrigem(conta);
        transacao.setDescricao("Dep\u00f3sito de R$ " + valor);
        transacao = transacaoRepository.save(transacao);
        return toDTO(transacao);
    }

    @Transactional
    public TransacaoDTO transferencia(Long contaOrigemId, Long contaDestinoId, BigDecimal valor) {
        if (valor.compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("Valor deve ser positivo");
        }
        if (contaOrigemId.equals(contaDestinoId)) {
            throw new BusinessException("Conta de origem e destino devem ser diferentes");
        }

        Conta origem = contaService.buscarConta(contaOrigemId);
        Conta destino = contaService.buscarConta(contaDestinoId);

        if (origem.getSaldo().compareTo(valor) < 0) {
            throw new BusinessException("Saldo insuficiente");
        }

        origem.setSaldo(origem.getSaldo().subtract(valor));
        destino.setSaldo(destino.getSaldo().add(valor));
        contaRepository.save(origem);
        contaRepository.save(destino);

        Transacao transacao = new Transacao();
        transacao.setTipo(TipoTransacao.TRANSFERENCIA);
        transacao.setValor(valor);
        transacao.setContaOrigem(origem);
        transacao.setContaDestino(destino);
        transacao.setDescricao("Transfer\u00eancia de R$ " + valor + " para conta " + destino.getNumero());
        transacao = transacaoRepository.save(transacao);
        return toDTO(transacao);
    }

    public List<TransacaoDTO> extrato(Long contaId) {
        List<Transacao> transacoes = transacaoRepository
                .findByContaOrigemIdOrContaDestinoIdOrderByDataHoraDesc(contaId, contaId);
        return transacoes.stream().map(this::toDTO).toList();
    }

    private TransacaoDTO toDTO(Transacao t) {
        TransacaoDTO dto = new TransacaoDTO();
        dto.setId(t.getId());
        dto.setTipo(t.getTipo());
        dto.setValor(t.getValor());
        dto.setDescricao(t.getDescricao());
        dto.setDataHora(t.getDataHora());
        dto.setContaOrigemId(t.getContaOrigem().getId());
        dto.setNumeroContaOrigem(t.getContaOrigem().getNumero());
        if (t.getContaDestino() != null) {
            dto.setContaDestinoId(t.getContaDestino().getId());
            dto.setNumeroContaDestino(t.getContaDestino().getNumero());
        }
        dto.setTipoLabel(t.getTipo().name());
        return dto;
    }
}
