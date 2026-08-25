package com.template.controller.functions;

import com.template.model.dto.MembrosDTO;

import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

public class MembrosFormManager {

    private final TextField txtNome;
    private final TextField txtAno;
    private final TextField txtCidade;
    private final TextField txtMinisterio;

    private final ComboBox<String> cmbEtapa;
    private final ComboBox<String> cmbCasaMissao;

    public MembrosFormManager(
            TextField txtNome,
            TextField txtAno,
            TextField txtCidade,
            TextField txtMinisterio,
            ComboBox<String> cmbEtapa,
            ComboBox<String> cmbCasaMissao) {

        this.txtNome = txtNome;
        this.txtAno = txtAno;
        this.txtCidade = txtCidade;
        this.txtMinisterio = txtMinisterio;
        this.cmbEtapa = cmbEtapa;
        this.cmbCasaMissao = cmbCasaMissao;
    }

    public MembrosDTO criarMembro() {

        return new MembrosDTO(
                txtNome.getText(),
                cmbEtapa.getValue(),
                Integer.parseInt(txtAno.getText()),
                txtCidade.getText(),
                cmbCasaMissao.getValue(),
                txtMinisterio.getText()
        );
    }

    public void atualizarMembro(MembrosDTO membro) {

        membro.setNome(txtNome.getText());
        membro.setEtapaFormativa(cmbEtapa.getValue());
        membro.setAno(Integer.parseInt(txtAno.getText()));
        membro.setCidade(txtCidade.getText());
        membro.setCasaMissao(cmbCasaMissao.getValue());
        membro.setMinisterio(txtMinisterio.getText());
    }

    public void preencherCampos(MembrosDTO membro) {

        txtNome.setText(membro.getNome());
        txtAno.setText(String.valueOf(membro.getAno()));
        txtCidade.setText(membro.getCidade());
        txtMinisterio.setText(membro.getMinisterio());

        cmbEtapa.setValue(membro.getEtapaFormativa());
        cmbCasaMissao.setValue(membro.getCasaMissao());
    }

    public void limparCampos() {

        txtNome.clear();
        txtAno.clear();
        txtCidade.clear();
        txtMinisterio.clear();

        cmbEtapa.setValue(null);
        cmbCasaMissao.setValue(null);
    }
}
