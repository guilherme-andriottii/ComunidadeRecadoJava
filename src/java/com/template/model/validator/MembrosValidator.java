package com.template.model.validador;

public class MembrosValidator {

    public static String validar(
            String nome,
            String ano,
            String cidade,
            String etapaFormativa,
            String casaMissao) {

        String erro;

        erro = validarCampoObrigatorio(
                "Nome",
                nome
        );

        if (erro != null) {
            return erro;
        }

        erro = validarCampoObrigatorio(
                "Ano",
                ano
        );

        if (erro != null) {
            return erro;
        }

        erro = validarCampoObrigatorio(
                "Cidade",
                cidade
        );

        if (erro != null) {
            return erro;
        }

        erro = validarCampoObrigatorio(
                "Etapa Formativa",
                etapaFormativa
        );

        if (erro != null) {
            return erro;
        }

        erro = validarCampoObrigatorio(
                "Casa de Missão",
                casaMissao
        );

        if (erro != null) {
            return erro;
        }

        int anoNumero;

        try {

            anoNumero = Integer.parseInt(ano);

        } catch (NumberFormatException e) {

            return "O ano deve conter apenas números.";
        }

        if ("Consagrado".equals(etapaFormativa)
                && anoNumero != 0) {

            return "Membros Consagrados devem colocar o número 0, pois já concluíram as etapas formativas.";
        }

        return null;
    }

    private static String validarCampoObrigatorio(
            String nomeCampo,
            String valor) {

        ValidarCamposObrigatorios validator =
                new ValidarCamposObrigatorios(nomeCampo);

        if (!validator.validar(valor)) {

            return validator.getErrorMessage();
        }

        return null;
    }
}