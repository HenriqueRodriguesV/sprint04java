package br.com.hospital.dao;

import br.com.hospital.beans.Especialidade;
import br.com.hospital.config.DBConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EspecialidadeDAO {

    public void cadastrar(Especialidade especialidade) throws SQLException {
        String sql = "INSERT INTO ESPECIALIDADE (ID, NOME) VALUES (?, ?)";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, especialidade.getId());
            stmt.setString(2, especialidade.getNome());
            stmt.executeUpdate();
        }
    }

    public List<Especialidade> listar() throws SQLException {
        List<Especialidade> especialidades = new ArrayList<>();
        String sql = "SELECT ID, NOME FROM ESPECIALIDADE";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("ID");
                String nome = rs.getString("NOME");
                especialidades.add(new Especialidade(id, nome));
            }
        }
        return especialidades;
    }

    public Especialidade buscarPorId(int id) throws SQLException {
        String sql = "SELECT ID, NOME FROM ESPECIALIDADE WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("NOME");
                    return new Especialidade(id, nome);
                }
            }
        }
        return null;
    }

    public void atualizar(Especialidade especialidadeAtualizada) throws SQLException {
        String sql = "UPDATE ESPECIALIDADE SET NOME = ? WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, especialidadeAtualizada.getNome());
            stmt.setInt(2, especialidadeAtualizada.getId());
            stmt.executeUpdate();
        }
    }

    public void remover(int id) throws SQLException {
        String sql = "DELETE FROM ESPECIALIDADE WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
