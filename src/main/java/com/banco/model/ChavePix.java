package com.banco.model;

import com.banco.model.enums.TipoChavePix;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
@Table(name = "chaves_pix")
public class ChavePix {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_chave", nullable = false, length = 10)
    private TipoChavePix tipoChave;

    @NotBlank
    @Column(nullable = false, unique = true, length = 100)
    private String chave;

    @Column(name = "data_cadastro", nullable = false)
    private LocalDateTime dataCadastro;

    @Column(nullable = false)
    private Boolean ativa = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "conta_id", nullable = false)
    private Conta conta;

    public ChavePix() {}

    public ChavePix(Long id, TipoChavePix tipoChave, String chave, LocalDateTime dataCadastro, Boolean ativa, Conta conta) {
        this.id = id;
        this.tipoChave = tipoChave;
        this.chave = chave;
        this.dataCadastro = dataCadastro;
        this.ativa = ativa;
        this.conta = conta;
    }

    @PrePersist
    public void prePersist() {
        if (dataCadastro == null) dataCadastro = LocalDateTime.now();
        if (ativa == null) ativa = true;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public TipoChavePix getTipoChave() { return tipoChave; }
    public void setTipoChave(TipoChavePix tipoChave) { this.tipoChave = tipoChave; }
    public String getChave() { return chave; }
    public void setChave(String chave) { this.chave = chave; }
    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }
    public Boolean getAtiva() { return ativa; }
    public void setAtiva(Boolean ativa) { this.ativa = ativa; }
    public Conta getConta() { return conta; }
    public void setConta(Conta conta) { this.conta = conta; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ChavePix chavePix = (ChavePix) o;
        return Objects.equals(id, chavePix.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }
}
