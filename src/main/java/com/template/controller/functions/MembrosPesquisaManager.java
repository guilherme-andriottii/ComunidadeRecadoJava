package com.template.controller.functions;

import com.template.model.dto.MembrosDTO;
import com.template.model.service.MembrosService;

import javafx.scene.control.TextField;

import java.util.function.Consumer;
import java.util.List;

public class MembrosPesquisaManager {

    private final TextField txtPesquisa;
    private final MembrosService service;

    public MembrosPesquisaManager(
            TextField txtPesquisa,
            MembrosService service) {

        this.txtPesquisa = txtPesquisa;
        this.service = service;
    }

    public void configurar(
            Consumer<List<MembrosDTO>> aoPesquisar) {

        txtPesquisa.textProperty().addListener(
                (obs, antigo, novo) -> {

                    List<MembrosDTO> resultado =
                            service.pesquisar(novo);

                    aoPesquisar.accept(resultado);
                }
        );
    }
}
