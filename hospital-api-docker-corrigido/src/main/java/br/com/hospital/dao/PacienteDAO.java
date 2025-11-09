package br.com.hospital.dao;

import br.com.hospital.beans.Paciente;
import br.com.hospital.config.DBConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PacienteDAO {

    public void cadastrar(Paciente paciente) throws SQLException {
        String sql = "INSERT INTO PACIENTE (ID, NOME, IDADE) VALUES (?, ?, ?)";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, paciente.getId());
            stmt.setString(2, paciente.getNome());
            stmt.setInt(3, paciente.getIdade());
            stmt.executeUpdate();
        }
    }

    public List<Paciente> listar() throws SQLException {
        List<Paciente> pacientes = new ArrayList<>();
        String sql = "SELECT ID, NOME, IDADE FROM PACIENTE";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("ID");
                String nome = rs.getString("NOME");
                int idade = rs.getInt("IDADE");
                pacientes.add(new Paciente(id, nome, idade));
            }
        }
        return pacientes;
    }

    public Paciente buscarPorId(int id) throws SQLException {
        String sql = "SELECT ID, NOME, IDADE FROM PACIENTE WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String nome = rs.getString("NOME");
                    int idade = rs.getInt("IDADE");
                    return new Paciente(id, nome, idade);
                }
            }
        }
        return null;
    }

    public void atualizar(Paciente pacienteAtualizado) throws SQLException {
        String sql = "UPDATE PACIENTE SET NOME = ?, IDADE = ? WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, pacienteAtualizado.getNome());
            stmt.setInt(2, pacienteAtualizado.getIdade());
            stmt.setInt(3, pacienteAtualizado.getId());
            stmt.executeUpdate();
        }
    }

    public void remover(int id) throws SQLException {
        String sql = "DELETE FROM PACIENTE WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
