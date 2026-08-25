package com.template.model.validador;

import java.util.ArrayList;
import java.util.List;

public class MembrosValidator {

    public static String validar(
            String nome,
            String ano,
            String cidade,
            String etapaFormativa,
            String casaMissao) {

        List<Validator<String>> validadores =
                new ArrayList<>();

        // Validação dos campos obrigatórios

        validadores.add(
                new ValidarCamposObrigatorios(
                        "Nome",
                        nome
                )
        );

        validadores.add(
                new ValidarCamposObrigatorios(
                        "Ano",
                        ano
                )
        );

        validadores.add(
                new ValidarCamposObrigatorios(
                        "Cidade",
                        cidade
                )
        );

        validadores.add(
                new ValidarCamposObrigatorios(
                        "Etapa Formativa",
                        etapaFormativa
                )
        );

        validadores.add(
                new ValidarCamposObrigatorios(
                        "Casa de Missão",
                        casaMissao
                )
        );

        // Executa os validadores sequencialmente

        for (Validator<String> validador : validadores) {

            if (!validador.validar(
                    validador.getValor())) {

                return validador.getMensagemErro();
            }
        }

        // Regra específica dos membros Consagrados

        if ("Consagrado".equals(etapaFormativa)) {

            int anoNumero = Integer.parseInt(ano);

            if (anoNumero != 0) {

                return "Membros Consagrados devem colocar o número 0, pois já concluíram as etapas formativas.";
            }
        }

        return null;
    }
}