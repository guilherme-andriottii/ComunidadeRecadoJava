package com.template.controller;

import com.template.controller.functions.MembrosComboManager;
import com.template.controller.functions.MembrosFormManager;
import com.template.controller.functions.MembrosInputManager;
import com.template.controller.functions.MembrosPesquisaManager;
import com.template.controller.functions.MembrosSelectionManager;
import com.template.controller.functions.MembrosTableManager;
import com.template.controller.functions.MembrosViewManager;

import com.template.model.dto.MembrosDTO;
import com.template.model.service.MembrosService;
import com.template.model.validator.MembrosValidator;
import com.template.util.DialogUtil;

import javafx.fxml.FXML;
import javafx.scene.control.*;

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


    private final MembrosService service =
            new MembrosService();

    private MembrosComboManager comboManager;

    private MembrosFormManager formManager;

    private MembrosInputManager inputManager;

    private MembrosTableManager tableManager;

    private MembrosSelectionManager selectionManager;

    private MembrosPesquisaManager pesquisaManager;

    private MembrosViewManager viewManager;


    @FXML
    public void initialize() {

        inicializarManagers();

        configurarTela();

        carregarTabela();
    }


    private void inicializarManagers() {

        comboManager = new MembrosComboManager(
                cmbEtapa,
                cmbCasaMissao
        );

        formManager = new MembrosFormManager(
                txtNome,
                txtAno,
                txtCidade,
                txtMinisterio,
                cmbEtapa,
                cmbCasaMissao
        );

        inputManager = new MembrosInputManager(
                txtAno
        );

        tableManager = new MembrosTableManager(
                tableMembros,
                colId,
                colNome,
                colEtapa,
                colAno,
                colCidade,
                colCasaMissao,
                colMinisterio
        );

        selectionManager =
                new MembrosSelectionManager(
                        tableMembros
                );

        pesquisaManager =
                new MembrosPesquisaManager(
                        txtPesquisa,
                        service
                );

        viewManager =
                new MembrosViewManager(
                        tableManager,
                        lblTotal
                );
    }


    private void configurarTela() {

        comboManager.configurar();

        inputManager.configurar();

        tableManager.configurar();

        configurarSelecao();

        configurarPesquisa();
    }


    private void configurarSelecao() {

        selectionManager.configurar(
                membro -> formManager.preencherCampos(membro)
        );
    }


    private void configurarPesquisa() {

        pesquisaManager.configurar(
                membros -> viewManager.atualizarTabela(membros)
        );
    }


    private void carregarTabela() {

        viewManager.atualizarTabela(
                service.listar()
        );
    }


    @FXML
    public void cadastrarMembro() {

        MembrosDTO membro;

        try {

            membro = formManager.criarMembro();

        } catch (NumberFormatException e) {

            DialogUtil.showError(
                    "O ano deve ser preenchido corretamente."
            );

            return;
        }

        String erro =
                MembrosValidator.validar(membro);

        if (erro != null) {

            DialogUtil.showError(erro);

            return;
        }

        service.cadastrar(membro);

        DialogUtil.showInfo(
                "Membro cadastrado com sucesso!"
        );

        carregarTabela();

        limparCampos();
    }


    @FXML
    public void atualizarMembro() {

        MembrosDTO selecionado =
                tableManager.obterSelecionado();

        if (selecionado == null) {

            DialogUtil.showError(
                    "Selecione um membro."
            );

            return;
        }

        try {

            formManager.atualizarMembro(
                    selecionado
            );

        } catch (NumberFormatException e) {

            DialogUtil.showError(
                    "O ano deve ser preenchido corretamente."
            );

            return;
        }

        String erro =
                MembrosValidator.validar(selecionado);

        if (erro != null) {

            DialogUtil.showError(erro);

            return;
        }

        service.atualizar(selecionado);

        DialogUtil.showInfo(
                "Membro atualizado com sucesso!"
        );

        carregarTabela();

        limparCampos();
    }


    @FXML
    public void excluirMembro() {

        MembrosDTO selecionado =
                tableManager.obterSelecionado();

        if (selecionado == null) {

            DialogUtil.showError(
                    "Selecione um membro."
            );

            return;
        }

        boolean confirmou =
                DialogUtil.showConfirmation(
                        "Deseja realmente excluir este membro?"
                );

        if (!confirmou) {
            return;
        }

        service.excluir(
                selecionado.getId()
        );

        DialogUtil.showInfo(
                "Membro excluído com sucesso!"
        );

        carregarTabela();

        limparCampos();
    }


    @FXML
    public void limparCampos() {

        formManager.limparCampos();

        viewManager.limparSelecao();
    }
}