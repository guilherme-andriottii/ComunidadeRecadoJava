package com.template.model.validador;

public class CamposObrigatoriosValidador
        implements Validador<String> {

    private final String nomeCampo;
    private final String valor;

    private String mensagemErro;

    public CamposObrigatoriosValidador(
            String nomeCampo,
            String valor) {

        this.nomeCampo = nomeCampo;
        this.valor = valor;
    }

    @Override
    public boolean validar(String valor) {

        if (valor == null || valor.trim().isEmpty()) {

            mensagemErro =
                    "O campo " + nomeCampo
                            + " é obrigatório.";

            return false;
        }

        mensagemErro = null;

        return true;
    }

    @Override
    public String getMensagemErro() {

        return mensagemErro;
    }

    @Override
    public String getValor() {

        return valor;
    }
}