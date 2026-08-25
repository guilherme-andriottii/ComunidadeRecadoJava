package com.template.model.dao;

import com.template.model.dto.MembrosDTO;

import static com.template.util.DialogUtil.showError;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class MembrosDAO {

    private static final Logger LOGGER = Logger.getLogger(MembrosDAO.class.getName());

    public void inserir(MembrosDTO membro) {

        String sql =
                "INSERT INTO membros(nome, etapa_formativa, ano, cidade, casa_missao, ministerio) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection conn = ConexaoBD.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, membro.getNome());
            stmt.setString(2, membro.getEtapaFormativa());
            stmt.setInt(3, membro.getAno());
            stmt.setString(4, membro.getCidade());
            stmt.setString(5, membro.getCasaMissao());
            stmt.setString(6, membro.getMinisterio());

            stmt.executeUpdate();

        } catch (SQLException e) {

            LOGGER.log(Level.SEVERE, "Erro ao cadastrar membro.", e);
            showError("Erro ao cadastrar membro:\n" + e.getMessage());
        }
    }

    public List<MembrosDTO> listar() {

        List<MembrosDTO> lista = new ArrayList<>();

        String sql = "SELECT * FROM membros ORDER BY nome";

        try (
                Connection conn = ConexaoBD.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                MembrosDTO membro = new MembrosDTO();

                membro.setId(rs.getInt("id"));
                membro.setNome(rs.getString("nome"));
                membro.setEtapaFormativa(rs.getString("etapa_formativa"));
                membro.setAno(rs.getInt("ano"));
                membro.setCidade(rs.getString("cidade"));
                membro.setCasaMissao(rs.getString("casa_missao"));
                membro.setMinisterio(rs.getString("ministerio"));

                lista.add(membro);
            }

        } catch (SQLException e) {

            LOGGER.log(Level.SEVERE, "Erro ao listar membros.", e);
            showError("Erro ao listar membros:\n" + e.getMessage());
        }

        return lista;
    }

    public void atualizar(MembrosDTO membro) {

        String sql =
                "UPDATE membros " +
                        "SET nome=?, etapa_formativa=?, ano=?, cidade=?, casa_missao=?, ministerio=? " +
                        "WHERE id=?";

        try (
                Connection conn = ConexaoBD.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, membro.getNome());
            stmt.setString(2, membro.getEtapaFormativa());
            stmt.setInt(3, membro.getAno());
            stmt.setString(4, membro.getCidade());
            stmt.setString(5, membro.getCasaMissao());
            stmt.setString(6, membro.getMinisterio());
            stmt.setInt(7, membro.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {

            LOGGER.log(Level.SEVERE, "Erro ao atualizar membro.", e);
            showError("Erro ao atualizar membro:\n" + e.getMessage());
        }
    }

    public void excluir(int id) {

        String sql = "DELETE FROM membros WHERE id=?";

        try (
                Connection conn = ConexaoBD.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {

            LOGGER.log(Level.SEVERE, "Erro ao excluir membro.", e);
            showError("Erro ao excluir membro:\n" + e.getMessage());
        }
    }

    public List<MembrosDTO> pesquisarPorNome(String nome) {

        List<MembrosDTO> lista = new ArrayList<>();

        String sql =
                "SELECT * FROM membros " +
                        "WHERE LOWER(nome) LIKE LOWER(?) " +
                        "ORDER BY nome";

        try (
                Connection conn = ConexaoBD.conectar();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {

            stmt.setString(1, "%" + nome + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                MembrosDTO membro = new MembrosDTO();

                membro.setId(rs.getInt("id"));
                membro.setNome(rs.getString("nome"));
                membro.setEtapaFormativa(rs.getString("etapa_formativa"));
                membro.setAno(rs.getInt("ano"));
                membro.setCidade(rs.getString("cidade"));
                membro.setCasaMissao(rs.getString("casa_missao"));
                membro.setMinisterio(rs.getString("ministerio"));

                lista.add(membro);
            }

            rs.close();

        } catch (SQLException e) {

            LOGGER.log(Level.SEVERE, "Erro ao pesquisar membros.", e);
            showError("Erro ao pesquisar membros:\n" + e.getMessage());
        }

        return lista;
    }
}