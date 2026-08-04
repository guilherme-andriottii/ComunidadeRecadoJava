package com.template.model.validator;

import com.template.model.dto.MembrosDTO;

public class MembrosValidator {

    public static String validar(MembrosDTO membro) {

        if (membro.getNome().isBlank()
                || membro.getCidade().isBlank()
                || membro.getEtapaFormativa() == null
                || membro.getCasaMissao() == null) {

            return "Preencha todos os campos obrigatórios.";
        }

        if (membro.getEtapaFormativa().equals("Consagrado")
                && membro.getAno() != 0) {

            return "Membros Consagrados devem colocar o número 0.";

        }

        return null;
    }

}