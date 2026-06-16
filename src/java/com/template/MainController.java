package com.template;

import com.template.dao.MembrosDAO;
import com.template.dto.MembrosDTO;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import javafx.fxml.FXML;

import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.Optional;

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

    private final MembrosDAO recadoDao =
            new MembrosDAO();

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
                                membro.getNome());

                        txtAno.setText(
                                String.valueOf(
                                        membro.getAno()));

                        txtCidade.setText(
                                membro.getCidade());

                        txtMinisterio.setText(
                                membro.getMinisterio());

                        cmbEtapa.setValue(
                                membro.getEtapaFormativa());

                        cmbCasaMissao.setValue(
                                membro.getCasaMissao());
                    }
                });

        txtAno.textProperty()
                .addListener((obs, old, novo) -> {

                    if (!novo.matches("\\d*")) {

                        txtAno.setText(
                                novo.replaceAll("[^\\d]", "")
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
                new PropertyValueFactory<>("id"));

        colNome.setCellValueFactory(
                new PropertyValueFactory<>("nome"));

        colEtapa.setCellValueFactory(
                new PropertyValueFactory<>("etapaFormativa"));

        colAno.setCellValueFactory(
                new PropertyValueFactory<>("ano"));

        colCidade.setCellValueFactory(
                new PropertyValueFactory<>("cidade"));

        colCasaMissao.setCellValueFactory(
                new PropertyValueFactory<>("casaMissao"));

        colMinisterio.setCellValueFactory(
                new PropertyValueFactory<>("ministerio"));
    }

    @FXML
    public void cadastrarMembro() {

        if (!validarCampos()) {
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

        lblMensagem.setText(
                "✓ Membro cadastrado com sucesso!"
        );

        carregarTabela();

        limparCampos();
    }

    @FXML
    public void atualizarMembro() {

        MembrosDTO selecionado =
                tableMembros.getSelectionModel()
                        .getSelectedItem();

        if (selecionado == null) {

            lblMensagem.setText(
                    "Selecione um membro."
            );

            return;
        }

        if (!validarCampos()) {
            return;
        }

        selecionado.setNome(
                txtNome.getText());

        selecionado.setEtapaFormativa(
                cmbEtapa.getValue());

        selecionado.setAno(
                Integer.parseInt(
                        txtAno.getText()));

        selecionado.setCidade(
                txtCidade.getText());

        selecionado.setCasaMissao(
                cmbCasaMissao.getValue());

        selecionado.setMinisterio(
                txtMinisterio.getText());

        recadoDao.atualizar(selecionado);

        lblMensagem.setText(
                "✓ Membro atualizado com sucesso!"
        );

        carregarTabela();

        limparCampos();
    }

    @FXML
    public void excluirMembro() {

        MembrosDTO selecionado =
                tableMembros.getSelectionModel()
                        .getSelectedItem();

        if (selecionado == null) {

            lblMensagem.setText(
                    "Selecione um membro."
            );

            return;
        }

        Alert alerta =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alerta.setTitle("Confirmação");

        alerta.setHeaderText(
                "Excluir membro");

        alerta.setContentText(
                "Deseja realmente excluir este membro?"
        );

        Optional<ButtonType> resultado =
                alerta.showAndWait();

        if (resultado.isPresent()
                && resultado.get()
                == ButtonType.OK) {

            recadoDao.excluir(
                    selecionado.getId());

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

        tableMembros.getSelectionModel()
                .clearSelection();
    }

    private boolean validarCampos() {

        if (txtNome.getText().isBlank()
                || txtAno.getText().isBlank()
                || txtCidade.getText().isBlank()
                || cmbEtapa.getValue() == null
                || cmbCasaMissao.getValue() == null) {

            lblMensagem.setText(
                    "Preencha todos os campos obrigatórios."
            );

            return false;
        }

        if (cmbEtapa.getValue()
                .equals("Consagrado")) {

            int ano =
                    Integer.parseInt(
                            txtAno.getText());

            if (ano != 0) {

                lblMensagem.setText(
                        "Membros Consagrados devem colocar o número 0, pois já concluíram as etapas formativas."
                );

                return false;
            }
        }

        return true;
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

    private void atualizarContador(
            int total
    ) {

        lblTotal.setText(
                "Total de membros cadastrados: "
                        + total
        );
    }
}