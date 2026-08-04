package com.template.controller.functions;

import com.template.model.dto.MembrosDTO;

import javafx.scene.control.TableView;

import java.util.function.Consumer;

public class MembrosSelectionManager {

    private final TableView<MembrosDTO> tableMembros;

    public MembrosSelectionManager(
            TableView<MembrosDTO> tableMembros) {

        this.tableMembros = tableMembros;
    }

    public void configurar(
            Consumer<MembrosDTO> aoSelecionar) {

        tableMembros
                .getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, antigo, membro) -> {

                    if (membro != null) {
                        aoSelecionar.accept(membro);
                    }
                });
    }
}
