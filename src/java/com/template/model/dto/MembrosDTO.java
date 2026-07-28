package com.template.model.dto;

public class MembrosDTO {

    private int id;
    private String nome;
    private String etapaFormativa;
    private int ano;

    private String cidade;
    private String casaMissao;
    private String ministerio;

    public MembrosDTO() {}

    public MembrosDTO(
            String nome,
            String etapaFormativa,
            int ano,
            String cidade,
            String casaMissao,
            String ministerio
    ) {
        this.nome = nome;
        this.etapaFormativa = etapaFormativa;
        this.ano = ano;
        this.cidade = cidade;
        this.casaMissao = casaMissao;
        this.ministerio = ministerio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEtapaFormativa() {
        return etapaFormativa;
    }

    public void setEtapaFormativa(String etapaFormativa) {
        this.etapaFormativa = etapaFormativa;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getCasaMissao() {
        return casaMissao;
    }

    public void setCasaMissao(String casaMissao) {
        this.casaMissao = casaMissao;
    }

    public String getMinisterio() {
        return ministerio;
    }

    public void setMinisterio(String ministerio) {
        this.ministerio = ministerio;
    }
}