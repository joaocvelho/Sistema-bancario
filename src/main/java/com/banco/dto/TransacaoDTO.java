package com.banco.dto;

import com.banco.model.enums.TipoTransacao;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransacaoDTO {

    private Long id;

    @NotNull(message = "Tipo de transa\u00e7\u00e3o \u00e9 obrigat\u00f3rio")
    private TipoTransacao tipo;

    @NotNull(message = "Valor \u00e9 obrigat\u00f3rio")
    @Positive(message = "Valor deve ser positivo")
    private BigDecimal valor;

    private String descricao;
    private LocalDateTime dataHora;

    @NotNull(message = "Conta de origem \u00e9 obrigat\u00f3ria")
    private Long contaOrigemId;

    private Long contaDestinoId;
    private String numeroContaOrigem;
    private String numeroContaDestino;
    private String tipoLabel;

    public TransacaoDTO() {}

    public TransacaoDTO(Long id, TipoTransacao tipo, BigDecimal valor, String descricao, LocalDateTime dataHora,
                        Long contaOrigemId, Long contaDestinoId, String numeroContaOrigem,
                        String numeroContaDestino, String tipoLabel) {
        this.id = id; this.tipo = tipo; this.valor = valor; this.descricao = descricao;
        this.dataHora = dataHora; this.contaOrigemId = contaOrigemId; this.contaDestinoId = contaDestinoId;
        this.numeroContaOrigem = numeroContaOrigem; this.numeroContaDestino = numeroContaDestino; this.tipoLabel = tipoLabel;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public TipoTransacao getTipo() { return tipo; }
    public void setTipo(TipoTransacao tipo) { this.tipo = tipo; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
    public Long getContaOrigemId() { return contaOrigemId; }
    public void setContaOrigemId(Long contaOrigemId) { this.contaOrigemId = contaOrigemId; }
    public Long getContaDestinoId() { return contaDestinoId; }
    public void setContaDestinoId(Long contaDestinoId) { this.contaDestinoId = contaDestinoId; }
    public String getNumeroContaOrigem() { return numeroContaOrigem; }
    public void setNumeroContaOrigem(String numeroContaOrigem) { this.numeroContaOrigem = numeroContaOrigem; }
    public String getNumeroContaDestino() { return numeroContaDestino; }
    public void setNumeroContaDestino(String numeroContaDestino) { this.numeroContaDestino = numeroContaDestino; }
    public String getTipoLabel() { return tipoLabel; }
    public void setTipoLabel(String tipoLabel) { this.tipoLabel = tipoLabel; }
}
