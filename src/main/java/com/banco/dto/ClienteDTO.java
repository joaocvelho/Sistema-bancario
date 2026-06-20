package com.banco.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class ClienteDTO {

    private Long id;

    @NotBlank(message = "Nome \u00e9 obrigat\u00f3rio")
    private String nome;

    @NotBlank(message = "CPF \u00e9 obrigat\u00f3rio")
    @Pattern(regexp = "\\d{11}", message = "CPF deve conter 11 d\u00edgitos")
    private String cpf;

    @Email(message = "Email inv\u00e1lido")
    private String email;

    private String telefone;
    private String endereco;

    public ClienteDTO() {}

    public ClienteDTO(Long id, String nome, String cpf, String email, String telefone, String endereco) {
        this.id = id; this.nome = nome; this.cpf = cpf; this.email = email; this.telefone = telefone; this.endereco = endereco;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
}
