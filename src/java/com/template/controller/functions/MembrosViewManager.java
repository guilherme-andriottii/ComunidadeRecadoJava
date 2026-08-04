package com.template.controller.functions;

import com.template.model.dto.MembrosDTO;

import javafx.scene.control.Label;

import java.util.List;

public class MembrosViewManager {

    private final MembrosTableManager tableManager;
    private final Label lblTotal;

    public MembrosViewManager(
            MembrosTableManager tableManager,
            Label lblTotal) {

        this.tableManager = tableManager;
        this.lblTotal = lblTotal;
    }

    public void atualizarTabela(List<MembrosDTO> membros) {

        tableManager.definirLista(membros);

        atualizarContador(membros.size());
    }

    public void atualizarContador(int total) {

        lblTotal.setText(
                "Total de membros cadastrados: " + total
        );
    }

    public void limparSelecao() {

        tableManager.limparSelecao();
    }
}
