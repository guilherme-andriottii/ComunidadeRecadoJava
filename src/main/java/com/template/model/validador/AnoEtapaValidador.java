package com.template.model.validador;

public class AnoEtapaValidador
        implements Validador<String> {

    private final String etapaFormativa;
    private final String valor;

    private String mensagemErro;

    public AnoEtapaValidador(
            String etapaFormativa,
            String valor) {

        this.etapaFormativa = etapaFormativa;
        this.valor = valor;
    }

    @Override
    public boolean validar(String valor) {

        if (!"Consagrado".equals(etapaFormativa)) {

            mensagemErro = null;

            return true;
        }

        try {

            int ano = Integer.parseInt(valor);

            if (ano != 0) {

                mensagemErro =
                        "Membros Consagrados devem colocar "
                                + "o número 0, pois já concluíram "
                                + "as etapas formativas.";

                return false;
            }

        } catch (NumberFormatException e) {

            mensagemErro =
                    "O ano da etapa deve ser um número.";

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