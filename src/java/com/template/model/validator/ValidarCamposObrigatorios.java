package com.template.model.validador;

public class ValidarCamposObrigatorios
        implements Validator<String> {

    private final String nomeCampo;
    private String mensagemErro;

    public ValidarCamposObrigatorios(String nomeCampo) {
        this.nomeCampo = nomeCampo;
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
    public String getErrorMessage() {

        return mensagemErro;
    }
}