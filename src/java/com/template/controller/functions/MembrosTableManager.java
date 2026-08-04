package com.template.controller.functions;

import com.template.model.dto.MembrosDTO;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class MembrosTableManager {

    private final TableView<MembrosDTO> tableMembros;

    private final TableColumn<MembrosDTO, Integer> colId;
    private final TableColumn<MembrosDTO, String> colNome;
    private final TableColumn<MembrosDTO, String> colEtapa;
    private final TableColumn<MembrosDTO, Integer> colAno;
    private final TableColumn<MembrosDTO, String> colCidade;
    private final TableColumn<MembrosDTO, String> colCasaMissao;
    private final TableColumn<MembrosDTO, String> colMinisterio;

    public MembrosTableManager(
            TableView<MembrosDTO> tableMembros,
            TableColumn<MembrosDTO, Integer> colId,
            TableColumn<MembrosDTO, String> colNome,
            TableColumn<MembrosDTO, String> colEtapa,
            TableColumn<MembrosDTO, Integer> colAno,
            TableColumn<MembrosDTO, String> colCidade,
            TableColumn<MembrosDTO, String> colCasaMissao,
            TableColumn<MembrosDTO, String> colMinisterio) {

        this.tableMembros = tableMembros;
        this.colId = colId;
        this.colNome = colNome;
        this.colEtapa = colEtapa;
        this.colAno = colAno;
        this.colCidade = colCidade;
        this.colCasaMissao = colCasaMissao;
        this.colMinisterio = colMinisterio;
    }

    public void configurar() {

        colId.setCellValueFactory(
                new PropertyValueFactory<>("id")
        );

        colNome.setCellValueFactory(
                new PropertyValueFactory<>("nome")
        );

        colEtapa.setCellValueFactory(
                new PropertyValueFactory<>("etapaFormativa")
        );

        colAno.setCellValueFactory(
                new PropertyValueFactory<>("ano")
        );

        colCidade.setCellValueFactory(
                new PropertyValueFactory<>("cidade")
        );

        colCasaMissao.setCellValueFactory(
                new PropertyValueFactory<>("casaMissao")
        );

        colMinisterio.setCellValueFactory(
                new PropertyValueFactory<>("ministerio")
        );
    }

    public void definirLista(List<MembrosDTO> membros) {

        ObservableList<MembrosDTO> lista =
                FXCollections.observableArrayList(membros);

        tableMembros.setItems(lista);
    }

    public MembrosDTO obterSelecionado() {

        return tableMembros
                .getSelectionModel()
                .getSelectedItem();
    }

    public void limparSelecao() {

        tableMembros
                .getSelectionModel()
                .clearSelection();
    }

    public TableView<MembrosDTO> getTableMembros() {

        return tableMembros;
    }
}
