package com.banco.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.math.BigDecimal;

public class PixDTO {

    @NotBlank(message = "Chave \u00e9 obrigat\u00f3ria")
    private String chave;

    @NotNull(message = "ID da conta \u00e9 obrigat\u00f3rio")
    private Long contaId;

    @NotNull(message = "Valor \u00e9 obrigat\u00f3rio")
    @Positive(message = "Valor deve ser positivo")
    private BigDecimal valor;

    private String descricao;

    public PixDTO() {}

    public PixDTO(String chave, Long contaId, BigDecimal valor, String descricao) {
        this.chave = chave; this.contaId = contaId; this.valor = valor; this.descricao = descricao;
    }

    public String getChave() { return chave; }
    public void setChave(String chave) { this.chave = chave; }
    public Long getContaId() { return contaId; }
    public void setContaId(Long contaId) { this.contaId = contaId; }
    public BigDecimal getValor() { return valor; }
    public void setValor(BigDecimal valor) { this.valor = valor; }
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
}
