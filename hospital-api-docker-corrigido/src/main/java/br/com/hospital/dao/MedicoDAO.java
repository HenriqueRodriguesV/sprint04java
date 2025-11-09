package br.com.hospital.dao;

import br.com.hospital.beans.Medico;
import br.com.hospital.beans.Especialidade;
import br.com.hospital.config.DBConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO {

    public void cadastrar(Medico medico) throws SQLException {
        String sql = "INSERT INTO MEDICO (ID, NOME, ESPECIALIDADE_ID) VALUES (?, ?, ?)";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, medico.getId());
            stmt.setString(2, medico.getNome());
            stmt.setInt(3, medico.getEspecialidade().getId());
            stmt.executeUpdate();
        }
    }

    public List<Medico> listar() throws SQLException {
        List<Medico> medicos = new ArrayList<>();
        String sql = "SELECT M.ID, M.NOME, E.ID AS ESPECIALIDADE_ID, E.NOME AS ESPECIALIDADE_NOME FROM MEDICO M JOIN ESPECIALIDADE E ON M.ESPECIALIDADE_ID = E.ID";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("ID");
                String nome = rs.getString("NOME");
                int especialidadeId = rs.getInt("ESPECIALIDADE_ID");
                String especialidadeNome = rs.getString("ESPECIALIDADE_NOME");
                Especialidade especialidade = new Especialidade(especialidadeId, especialidadeNome);
                medicos.add(new Medico(id, nome, especialidade));
            }
        }
        return medicos;
    }

    public Medico buscarPorId(int id) throws SQLException {
        String sql = "SELECT M.ID, M.NOME, E.ID AS ESPECIALIDADE_ID, E.NOME AS ESPECIALIDADE_NOME FROM MEDICO M JOIN ESPECIALIDADE E ON M.ESPECIALIDADE_ID = E.ID WHERE M.ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("NOME");
                    int especialidadeId = rs.getInt("ESPECIALIDADE_ID");
                    String especialidadeNome = rs.getString("ESPECIALIDADE_NOME");
                    Especialidade especialidade = new Especialidade(especialidadeId, especialidadeNome);
                    return new Medico(id, nome, especialidade);
                }
            }
        }
        return null;
    }

    public void atualizar(Medico medicoAtualizado) throws SQLException {
        String sql = "UPDATE MEDICO SET NOME = ?, ESPECIALIDADE_ID = ? WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, medicoAtualizado.getNome());
            stmt.setInt(2, medicoAtualizado.getEspecialidade().getId());
            stmt.setInt(3, medicoAtualizado.getId());
            stmt.executeUpdate();
        }
    }

    public void remover(int id) throws SQLException {
        String sql = "DELETE FROM MEDICO WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
