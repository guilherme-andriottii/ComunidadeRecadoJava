package com.template.model.dao;

import com.template.model.dto.MembrosDTO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MembrosDAO {

    public void inserir(MembrosDTO membro) {

        String sql =
                "INSERT INTO membros(nome, etapa_formativa, ano, cidade, casa_missao, ministerio) " +
                        "VALUES (?, ?, ?, ?, ?, ?)";

        try (
                Connection conn = ConexaoBD.conectar();
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setString(1, membro.getNome());
            stmt.setString(2, membro.getEtapaFormativa());
            stmt.setInt(3, membro.getAno());
            stmt.setString(4, membro.getCidade());
            stmt.setString(5, membro.getCasaMissao());
            stmt.setString(6, membro.getMinisterio());

            stmt.execute();

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }

    public List<MembrosDTO> listar() {

        List<MembrosDTO> lista = new ArrayList<>();

        String sql = "SELECT * FROM membros ORDER BY nome";

        try (
                Connection conn = ConexaoBD.conectar();
                PreparedStatement stmt =
                        conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                MembrosDTO membro =
                        new MembrosDTO();

                membro.setId(
                        rs.getInt("id"));

                membro.setNome(
                        rs.getString("nome"));

                membro.setEtapaFormativa(
                        rs.getString("etapa_formativa"));

                membro.setAno(
                        rs.getInt("ano"));

                membro.setCidade(
                        rs.getString("cidade"));

                membro.setCasaMissao(
                        rs.getString("casa_missao"));

                membro.setMinisterio(
                        rs.getString("ministerio"));

                lista.add(membro);
            }

        } catch (SQLException e) {

            e.printStackTrace();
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
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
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

            e.printStackTrace();
        }
    }

    public void excluir(int id) {

        String sql =
                "DELETE FROM membros WHERE id=?";

        try (
                Connection conn = ConexaoBD.conectar();
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setInt(1, id);

            stmt.executeUpdate();

        } catch (SQLException e) {

            e.printStackTrace();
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
                PreparedStatement stmt =
                        conn.prepareStatement(sql)
        ) {

            stmt.setString(1, "%" + nome + "%");

            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {

                MembrosDTO membro =
                        new MembrosDTO();

                membro.setId(
                        rs.getInt("id"));

                membro.setNome(
                        rs.getString("nome"));

                membro.setEtapaFormativa(
                        rs.getString("etapa_formativa"));

                membro.setAno(
                        rs.getInt("ano"));

                membro.setCidade(
                        rs.getString("cidade"));

                membro.setCasaMissao(
                        rs.getString("casa_missao"));

                membro.setMinisterio(
                        rs.getString("ministerio"));

                lista.add(membro);
            }

        } catch (SQLException e) {

            e.printStackTrace();
        }

        return lista;
    }
}