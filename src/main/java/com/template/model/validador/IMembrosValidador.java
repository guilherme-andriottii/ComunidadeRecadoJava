package com.template.model.validador;

public interface IMembrosValidador {

    String validar(
            String nome,
            String ano,
            String cidade,
            String etapaFormativa,
            String casaMissao
    );
}