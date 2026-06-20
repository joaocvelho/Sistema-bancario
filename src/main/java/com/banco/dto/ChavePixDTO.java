package com.banco.dto;

import com.banco.model.enums.TipoChavePix;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class ChavePixDTO {

    private Long id;

    @NotNull(message = "Tipo de chave \u00e9 obrigat\u00f3rio")
    private TipoChavePix tipoChave;

    @NotBlank(message = "Chave \u00e9 obrigat\u00f3ria")
    private String chave;

    @NotNull(message = "ID da conta \u00e9 obrigat\u00f3rio")
    private Long contaId;

    private String numeroConta;
    private String titularNome;
    private LocalDateTime dataCadastro;
    private Boolean ativa;

    public ChavePixDTO() {}

    public ChavePixDTO(Long id, TipoChavePix tipoChave, String chave, Long contaId, String numeroConta,
                       String titularNome, LocalDateTime dataCadastro, Boolean ativa) {
        this.id = id; this.tipoChave = tipoChave; this.chave = chave; this.contaId = contaId;
        this.numeroConta = numeroConta; this.titularNome = titularNome; this.dataCadastro = dataCadastro; this.ativa = ativa;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public TipoChavePix getTipoChave() { return tipoChave; }
    public void setTipoChave(TipoChavePix tipoChave) { this.tipoChave = tipoChave; }
    public String getChave() { return chave; }
    public void setChave(String chave) { this.chave = chave; }
    public Long getContaId() { return contaId; }
    public void setContaId(Long contaId) { this.contaId = contaId; }
    public String getNumeroConta() { return numeroConta; }
    public void setNumeroConta(String numeroConta) { this.numeroConta = numeroConta; }
    public String getTitularNome() { return titularNome; }
    public void setTitularNome(String titularNome) { this.titularNome = titularNome; }
    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }
    public Boolean getAtiva() { return ativa; }
    public void setAtiva(Boolean ativa) { this.ativa = ativa; }
}
