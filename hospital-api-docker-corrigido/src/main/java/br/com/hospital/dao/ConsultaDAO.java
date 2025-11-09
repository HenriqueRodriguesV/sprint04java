package br.com.hospital.dao;

import br.com.hospital.beans.Consulta;
import br.com.hospital.beans.Medico;
import br.com.hospital.beans.Paciente;
import br.com.hospital.config.DBConfig;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ConsultaDAO {

    private PacienteDAO pacienteDAO = new PacienteDAO();
    private MedicoDAO medicoDAO = new MedicoDAO();

    public void cadastrar(Consulta consulta) throws SQLException {
        String sql = "INSERT INTO CONSULTA (ID, DATA_CONSULTA, PACIENTE_ID, MEDICO_ID) VALUES (?, ?, ?, ?)";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, consulta.getId());
            stmt.setString(2, consulta.getData());
            stmt.setInt(3, consulta.getPaciente().getId());
            stmt.setInt(4, consulta.getMedico().getId());
            stmt.executeUpdate();
        }
    }

    public List<Consulta> listar() throws SQLException {
        List<Consulta> consultas = new ArrayList<>();
        String sql = "SELECT ID, DATA_CONSULTA, PACIENTE_ID, MEDICO_ID FROM CONSULTA";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) {
                int id = rs.getInt("ID");
                String data = rs.getString("DATA_CONSULTA");
                int pacienteId = rs.getInt("PACIENTE_ID");
                int medicoId = rs.getInt("MEDICO_ID");

                Paciente paciente = pacienteDAO.buscarPorId(pacienteId);
                Medico medico = medicoDAO.buscarPorId(medicoId);

                consultas.add(new Consulta(id, data, paciente, medico));
            }
        }
        return consultas;
    }

    public Consulta buscarPorId(int id) throws SQLException {
        String sql = "SELECT ID, DATA_CONSULTA, PACIENTE_ID, MEDICO_ID FROM CONSULTA WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    String data = rs.getString("DATA_CONSULTA");
                    int pacienteId = rs.getInt("PACIENTE_ID");
                    int medicoId = rs.getInt("MEDICO_ID");

                    Paciente paciente = pacienteDAO.buscarPorId(pacienteId);
                    Medico medico = medicoDAO.buscarPorId(medicoId);

                    return new Consulta(id, data, paciente, medico);
                }
            }
        }
        return null;
    }

    public void atualizar(Consulta consultaAtualizada) throws SQLException {
        String sql = "UPDATE CONSULTA SET DATA_CONSULTA = ?, PACIENTE_ID = ?, MEDICO_ID = ? WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setString(1, consultaAtualizada.getData());
            stmt.setInt(2, consultaAtualizada.getPaciente().getId());
            stmt.setInt(3, consultaAtualizada.getMedico().getId());
            stmt.setInt(4, consultaAtualizada.getId());
            stmt.executeUpdate();
        }
    }

    public void remover(int id) throws SQLException {
        String sql = "DELETE FROM CONSULTA WHERE ID = ?";
        try (Connection conexao = DBConfig.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
