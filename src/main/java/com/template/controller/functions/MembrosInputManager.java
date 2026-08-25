package com.template.controller.functions;

import javafx.scene.control.TextField;

public class MembrosInputManager {

    private final TextField txtAno;

    public MembrosInputManager(TextField txtAno) {
        this.txtAno = txtAno;
    }

    public void configurar() {

        txtAno.textProperty().addListener((obs, antigo, novo) -> {

            if (!novo.matches("\\d*")) {

                txtAno.setText(
                        novo.replaceAll("[^\\d]", "")
                );
            }
        });
    }
}
