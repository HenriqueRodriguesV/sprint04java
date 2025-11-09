package br.com.hospital.service;

import br.com.hospital.beans.Especialidade;
import br.com.hospital.dao.EspecialidadeDAO;
import java.sql.SQLException;
import java.util.List;

public class EspecialidadeService {

    private EspecialidadeDAO dao = new EspecialidadeDAO();

    public void cadastrar(Especialidade especialidade) throws Exception {
        if (especialidade.getNome() == null || especialidade.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da especialidade não pode ser vazio.");
        }
        // Simulação de regra de negócio: ID deve ser único
        if (dao.buscarPorId(especialidade.getId()) != null) {
            throw new IllegalArgumentException("ID de especialidade já cadastrado.");
        }
        dao.cadastrar(especialidade);
    }

    public List<Especialidade> listar() throws SQLException {
        return dao.listar();
    }

    public Especialidade buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public void atualizar(Especialidade especialidade) throws Exception {
        if (especialidade.getNome() == null || especialidade.getNome().trim().isEmpty()) {
            throw new IllegalArgumentException("O nome da especialidade não pode ser vazio.");
        }
        if (dao.buscarPorId(especialidade.getId()) == null) {
            throw new IllegalArgumentException("Especialidade não encontrada para atualização.");
        }
        dao.atualizar(especialidade);
    }

    public void remover(int id) throws SQLException {
        dao.remover(id);
    }
}
