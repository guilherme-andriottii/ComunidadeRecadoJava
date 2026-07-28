package com.template.model.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {

    private static final String URL =
            "jdbc:postgresql://localhost:5432/ComunidadeRecado";

    private static final String USUARIO = "postgres";

    private static final String SENHA = "postgres";

    public static Connection conectar() {

        try {

            return DriverManager.getConnection(
                    URL,
                    USUARIO,
                    SENHA
            );

        } catch (SQLException e) {

            throw new RuntimeException(
                    "Erro na conexão: " + e.getMessage()
            );
        }
    }
}
