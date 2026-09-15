package com.template.controller;

import com.template.model.dao.MembrosDAO;
import com.template.model.dto.MembrosDTO;
import com.template.model.validador.IMembrosValidador;
import com.template.util.DialogUtil;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class MainController {

    @FXML
    private TextField txtNome;

    @FXML
    private TextField txtAno;

    @FXML
    private TextField txtCidade;

    @FXML
    private TextField txtMinisterio;

    @FXML
    private TextField txtPesquisa;

    @FXML
    private ComboBox<String> cmbEtapa;

    @FXML
    private ComboBox<String> cmbCasaMissao;

    @FXML
    private Label lblMensagem;

    @FXML
    private Label lblTotal;

    @FXML
    private TableView<MembrosDTO> tableMembros;

    @FXML
    private TableColumn<MembrosDTO, Integer> colId;

    @FXML
    private TableColumn<MembrosDTO, String> colNome;

    @FXML
    private TableColumn<MembrosDTO, String> colEtapa;

    @FXML
    private TableColumn<MembrosDTO, Integer> colAno;

    @FXML
    private TableColumn<MembrosDTO, String> colCidade;

    @FXML
    private TableColumn<MembrosDTO, String> colCasaMissao;

    @FXML
    private TableColumn<MembrosDTO, String> colMinisterio;

    private final MembrosDAO recadoDao;

    private final IMembrosValidador membrosValidador;

    public MainController(
            IMembrosValidador membrosValidador) {

        this.membrosValidador = membrosValidador;

        this.recadoDao = new MembrosDAO();
    }

    @FXML
    public void initialize() {

        configurarCombos();

        configurarTabela();

        carregarTabela();

        configurarPesquisa();

        tableMembros.getSelectionModel()
                .selectedItemProperty()
                .addListener((obs, old, membro) -> {

                    if (membro != null) {

                        txtNome.setText(
                                membro.getNome()
                        );

                        txtAno.setText(
                                String.valueOf(
                                        membro.getAno()
                                )
                        );

                        txtCidade.setText(
                                membro.getCidade()
                        );

                        txtMinisterio.setText(
                                membro.getMinisterio()
                        );

                        cmbEtapa.setValue(
                                membro.getEtapaFormativa()
                        );

                        cmbCasaMissao.setValue(
                                membro.getCasaMissao()
                        );
                    }
                });

        txtAno.textProperty()
                .addListener((obs, old, novo) -> {

                    if (!novo.matches("\\d*")) {

                        txtAno.setText(
                                novo.replaceAll(
                                        "[^\\d]",
                                        ""
                                )
                        );
                    }
                });
    }

    private void configurarCombos() {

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

    private void configurarTabela() {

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

    @FXML
    public void cadastrarMembro() {

        String erro =
                membrosValidador.validar(
                        txtNome.getText(),
                        txtAno.getText(),
                        txtCidade.getText(),
                        cmbEtapa.getValue(),
                        cmbCasaMissao.getValue()
                );

        if (erro != null) {

            DialogUtil.showError(erro);

            return;
        }

        MembrosDTO membro =
                new MembrosDTO(
                        txtNome.getText(),
                        cmbEtapa.getValue(),
                        Integer.parseInt(
                                txtAno.getText()
                        ),
                        txtCidade.getText(),
                        cmbCasaMissao.getValue(),
                        txtMinisterio.getText()
                );

        recadoDao.inserir(membro);

        DialogUtil.showInfo(
                "Membro cadastrado com sucesso!"
        );

        carregarTabela();

        limparCampos();
    }

    @FXML
    public void atualizarMembro() {

        MembrosDTO selecionado =
                tableMembros
                        .getSelectionModel()
                        .getSelectedItem();

        if (selecionado == null) {

            DialogUtil.showError(
                    "Selecione um membro."
            );

            return;
        }

        String erro =
                membrosValidador.validar(
                        txtNome.getText(),
                        txtAno.getText(),
                        txtCidade.getText(),
                        cmbEtapa.getValue(),
                        cmbCasaMissao.getValue()
                );

        if (erro != null) {

            DialogUtil.showError(erro);

            return;
        }

        selecionado.setNome(
                txtNome.getText()
        );

        selecionado.setEtapaFormativa(
                cmbEtapa.getValue()
        );

        selecionado.setAno(
                Integer.parseInt(
                        txtAno.getText()
                )
        );

        selecionado.setCidade(
                txtCidade.getText()
        );

        selecionado.setCasaMissao(
                cmbCasaMissao.getValue()
        );

        selecionado.setMinisterio(
                txtMinisterio.getText()
        );

        recadoDao.atualizar(selecionado);

        DialogUtil.showInfo(
                "Membro atualizado com sucesso!"
        );

        carregarTabela();

        limparCampos();
    }

    @FXML
    public void excluirMembro() {

        MembrosDTO selecionado =
                tableMembros
                        .getSelectionModel()
                        .getSelectedItem();

        if (selecionado == null) {

            DialogUtil.showError(
                    "Selecione um membro."
            );

            return;
        }

        if (DialogUtil.showConfirmation(
                "Deseja realmente excluir este membro?"
        )) {

            recadoDao.excluir(
                    selecionado.getId()
            );

            lblMensagem.setText(
                    "✓ Membro excluído com sucesso!"
            );

            carregarTabela();

            limparCampos();
        }
    }

    @FXML
    public void limparCampos() {

        txtNome.clear();

        txtAno.clear();

        txtCidade.clear();

        txtMinisterio.clear();

        cmbEtapa.setValue(null);

        cmbCasaMissao.setValue(null);

        tableMembros
                .getSelectionModel()
                .clearSelection();
    }

    private void configurarPesquisa() {

        txtPesquisa.textProperty()
                .addListener((obs, antigo, novo) -> {

                    ObservableList<MembrosDTO> lista =
                            FXCollections.observableArrayList(
                                    recadoDao.pesquisarPorNome(
                                            novo
                                    )
                            );

                    tableMembros.setItems(lista);

                    atualizarContador(
                            lista.size()
                    );
                });
    }

    private void carregarTabela() {

        ObservableList<MembrosDTO> lista =
                FXCollections.observableArrayList(
                        recadoDao.listar()
                );

        tableMembros.setItems(lista);

        atualizarContador(
                lista.size()
        );
    }

    private void atualizarContador(int total) {

        lblTotal.setText(
                "Total de membros cadastrados: "
                        + total
        );
    }
}