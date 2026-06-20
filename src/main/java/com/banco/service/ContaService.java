package com.banco.service;

import com.banco.dto.ContaDTO;
import com.banco.exception.BusinessException;
import com.banco.exception.ResourceNotFoundException;
import com.banco.model.Cliente;
import com.banco.model.Conta;
import com.banco.repository.ClienteRepository;
import com.banco.repository.ContaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Random;

@Service
public class ContaService {

    private final ContaRepository contaRepository;
    private final ClienteRepository clienteRepository;

    @Autowired
    public ContaService(ContaRepository contaRepository, ClienteRepository clienteRepository) {
        this.contaRepository = contaRepository;
        this.clienteRepository = clienteRepository;
    }

    public ContaDTO criar(ContaDTO dto) {
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente n\u00e3o encontrado: " + dto.getClienteId()));

        if (contaRepository.existsByNumero(dto.getNumero())) {
            throw new BusinessException("N\u00famero de conta j\u00e1 existe: " + dto.getNumero());
        }

        Conta conta = new Conta();
        conta.setNumero(dto.getNumero());
        conta.setAgencia(dto.getAgencia());
        conta.setTipoConta(dto.getTipoConta());
        conta.setSaldo(BigDecimal.ZERO);
        conta.setCliente(cliente);
        conta = contaRepository.save(conta);
        return toDTO(conta);
    }

    public List<ContaDTO> listarTodas() {
        return contaRepository.findAll().stream().map(this::toDTO).toList();
    }

    public ContaDTO buscarPorId(Long id) {
        return toDTO(buscarConta(id));
    }

    public ContaDTO buscarPorNumero(String numero) {
        Conta conta = contaRepository.findByNumero(numero)
                .orElseThrow(() -> new ResourceNotFoundException("Conta n\u00e3o encontrada: " + numero));
        return toDTO(conta);
    }

    public List<ContaDTO> listarPorCliente(Long clienteId) {
        return contaRepository.findByClienteId(clienteId).stream().map(this::toDTO).toList();
    }

    public ContaDTO ativar(Long id) {
        Conta conta = buscarConta(id);
        conta.setAtiva(true);
        conta = contaRepository.save(conta);
        return toDTO(conta);
    }

    public ContaDTO desativar(Long id) {
        Conta conta = buscarConta(id);
        if (conta.getSaldo().compareTo(BigDecimal.ZERO) > 0) {
            throw new BusinessException("N\u00e3o \u00e9 poss\u00edvel desativar conta com saldo positivo");
        }
        conta.setAtiva(false);
        conta = contaRepository.save(conta);
        return toDTO(conta);
    }

    public String gerarNumeroConta() {
        Random random = new Random();
        String numero;
        do {
            numero = String.format("%06d-%d", random.nextInt(1000000), random.nextInt(9) + 1);
        } while (contaRepository.existsByNumero(numero));
        return numero;
    }

    Conta buscarConta(Long id) {
        Conta conta = contaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Conta n\u00e3o encontrada: " + id));
        if (!conta.getAtiva()) {
            throw new BusinessException("Conta " + conta.getNumero() + " est\u00e1 desativada");
        }
        return conta;
    }

    private ContaDTO toDTO(Conta conta) {
        ContaDTO dto = new ContaDTO();
        dto.setId(conta.getId());
        dto.setNumero(conta.getNumero());
        dto.setAgencia(conta.getAgencia());
        dto.setTipoConta(conta.getTipoConta());
        dto.setClienteId(conta.getCliente().getId());
        dto.setClienteNome(conta.getCliente().getNome());
        dto.setSaldo(conta.getSaldo().toString());
        dto.setAtiva(conta.getAtiva());
        return dto;
    }
}
