package com.template.model.validador;

import java.util.ArrayList;
import java.util.List;

public class MembrosValidador
        implements IMembrosValidador {

    @Override
    public String validar(
            String nome,
            String ano,
            String cidade,
            String etapaFormativa,
            String casaMissao) {

        List<Validador<String>> validadores =
                new ArrayList<>();

        validadores.add(
                new CamposObrigatoriosValidador(
                        "Nome",
                        nome
                )
        );

        validadores.add(
                new CamposObrigatoriosValidador(
                        "Ano",
                        ano
                )
        );

        validadores.add(
                new CamposObrigatoriosValidador(
                        "Cidade",
                        cidade
                )
        );

        validadores.add(
                new CamposObrigatoriosValidador(
                        "Etapa Formativa",
                        etapaFormativa
                )
        );

        validadores.add(
                new CamposObrigatoriosValidador(
                        "Casa de Missão",
                        casaMissao
                )
        );

        validadores.add(
                new AnoEtapaValidador(
                        etapaFormativa,
                        ano
                )
        );

        for (Validador<String> validador : validadores) {

            if (!validador.validar(
                    validador.getValor())) {

                return validador.getMensagemErro();
            }
        }

        return null;
    }
}