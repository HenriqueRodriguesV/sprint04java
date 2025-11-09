package br.com.hospital.service;

import br.com.hospital.beans.Medico;
import br.com.hospital.dao.MedicoDAO;
import java.sql.SQLException;
import java.util.List;

public class MedicoService {

    private MedicoDAO dao = new MedicoDAO();

    public void cadastrar(Medico medico) throws Exception {
        if (medico.getNome() == null || medico.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do médico não pode ser vazio.");
        }
        if (medico.getEspecialidade() == null) {
            throw new IllegalArgumentException("A especialidade do médico é obrigatória.");
        }
        // Simulação de regra de negócio: ID deve ser único
        if (dao.buscarPorId(medico.getId()) != null) {
            throw new IllegalArgumentException("ID de médico já cadastrado.");
        }
        dao.cadastrar(medico);
    }

    public List<Medico> listar() throws SQLException {
        return dao.listar();
    }

    public Medico buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public void atualizar(Medico medico) throws Exception {
        if (medico.getNome() == null || medico.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome do médico não pode ser vazio.");
        }
        if (medico.getEspecialidade() == null) {
            throw new IllegalArgumentException("A especialidade do médico é obrigatória.");
        }
        if (dao.buscarPorId(medico.getId()) == null) {
            throw new IllegalArgumentException("Médico não encontrado para atualização.");
        }
        dao.atualizar(medico);
    }

    public void remover(int id) throws SQLException {
        dao.remover(id);
    }
}
