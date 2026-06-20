package com.banco.dto;

import com.banco.model.enums.TipoConta;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ContaDTO {

    private Long id;

    @NotBlank(message = "N\u00famero da conta \u00e9 obrigat\u00f3rio")
    private String numero;

    @NotBlank(message = "Ag\u00eancia \u00e9 obrigat\u00f3ria")
    private String agencia;

    @NotNull(message = "Tipo de conta \u00e9 obrigat\u00f3rio")
    private TipoConta tipoConta;

    @NotNull(message = "ID do cliente \u00e9 obrigat\u00f3rio")
    private Long clienteId;

    private String clienteNome;
    private String saldo;
    private Boolean ativa;

    public ContaDTO() {}

    public ContaDTO(Long id, String numero, String agencia, TipoConta tipoConta, Long clienteId, String clienteNome, String saldo, Boolean ativa) {
        this.id = id; this.numero = numero; this.agencia = agencia; this.tipoConta = tipoConta;
        this.clienteId = clienteId; this.clienteNome = clienteNome; this.saldo = saldo; this.ativa = ativa;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }
    public String getAgencia() { return agencia; }
    public void setAgencia(String agencia) { this.agencia = agencia; }
    public TipoConta getTipoConta() { return tipoConta; }
    public void setTipoConta(TipoConta tipoConta) { this.tipoConta = tipoConta; }
    public Long getClienteId() { return clienteId; }
    public void setClienteId(Long clienteId) { this.clienteId = clienteId; }
    public String getClienteNome() { return clienteNome; }
    public void setClienteNome(String clienteNome) { this.clienteNome = clienteNome; }
    public String getSaldo() { return saldo; }
    public void setSaldo(String saldo) { this.saldo = saldo; }
    public Boolean getAtiva() { return ativa; }
    public void setAtiva(Boolean ativa) { this.ativa = ativa; }
}
