package com.template.model.service;

import java.util.List;

import com.template.model.dao.MembrosDAO;
import com.template.model.dto.MembrosDTO;

public class MembrosService {

    private final MembrosDAO dao = new MembrosDAO();

    public void cadastrar(MembrosDTO membro) {
        dao.inserir(membro);
    }

    public void atualizar(MembrosDTO membro) {
        dao.atualizar(membro);
    }

    public void excluir(int id) {
        dao.excluir(id);
    }

    public List<MembrosDTO> listar() {
        return dao.listar();
    }

    public List<MembrosDTO> pesquisar(String nome) {
        return dao.pesquisarPorNome(nome);
    }
}