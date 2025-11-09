package br.com.hospital.service;

import br.com.hospital.beans.Paciente;
import br.com.hospital.dao.PacienteDAO;
import java.sql.SQLException;
import java.util.List;

public class PacienteService {

    private PacienteDAO dao = new PacienteDAO();

    public void cadastrar(Paciente paciente) throws Exception {
        if (paciente.getNome() == null || paciente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do paciente não pode ser vazio.");
        }
        if (paciente.getIdade() < 0) {
            throw new IllegalArgumentException("A idade do paciente não pode ser negativa.");
        }
        // Simulação de regra de negócio: ID deve ser único
        if (dao.buscarPorId(paciente.getId()) != null) {
            throw new IllegalArgumentException("ID de paciente já cadastrado.");
        }
        dao.cadastrar(paciente);
    }

    public List<Paciente> listar() throws SQLException {
        return dao.listar();
    }

    public Paciente buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public void atualizar(Paciente paciente) throws Exception {
        if (paciente.getNome() == null || paciente.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do paciente não pode ser vazio.");
        }
        if (paciente.getIdade() < 0) {
            throw new IllegalArgumentException("A idade do paciente não pode ser negativa.");
        }
        if (dao.buscarPorId(paciente.getId()) == null) {
            throw new IllegalArgumentException("Paciente não encontrado para atualização.");
        }
        dao.atualizar(paciente);
    }

    public void remover(int id) throws SQLException {
        dao.remover(id);
    }
}
