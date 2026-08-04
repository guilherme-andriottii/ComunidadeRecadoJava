package com.template.controller.functions;

import javafx.scene.control.ComboBox;

public class MembrosComboManager {

    private final ComboBox<String> cmbEtapa;
    private final ComboBox<String> cmbCasaMissao;

    public MembrosComboManager(
            ComboBox<String> cmbEtapa,
            ComboBox<String> cmbCasaMissao) {

        this.cmbEtapa = cmbEtapa;
        this.cmbCasaMissao = cmbCasaMissao;
    }

    public void configurar() {

        cmbEtapa.getItems().addAll(
                "Vocacional",
                "Postulantado",
                "Discipulado",
                "Consagrado"
        );

        cmbCasaMissao.getItems().addAll(
                "Fortaleza",
                "Tatuí",
                "França"
        );
    }
}