package br.com.hospital.service;

import br.com.hospital.beans.Consulta;
import br.com.hospital.dao.ConsultaDAO;
import java.sql.SQLException;
import java.util.List;

public class ConsultaService {

    private ConsultaDAO dao = new ConsultaDAO();
    private PacienteService pacienteService = new PacienteService();
    private MedicoService medicoService = new MedicoService();

    public void cadastrar(Consulta consulta) throws Exception {
        if (consulta.getData() == null || consulta.getData().trim().isEmpty()) {
            throw new IllegalArgumentException("A data da consulta não pode ser vazia.");
        }
        if (consulta.getPaciente() == null || pacienteService.buscarPorId(consulta.getPaciente().getId()) == null) {
            throw new IllegalArgumentException("Paciente inválido ou não encontrado.");
        }
        if (consulta.getMedico() == null || medicoService.buscarPorId(consulta.getMedico().getId()) == null) {
            throw new IllegalArgumentException("Médico inválido ou não encontrado.");
        }
        // Simulação de regra de negócio: ID deve ser único
        if (dao.buscarPorId(consulta.getId()) != null) {
            throw new IllegalArgumentException("ID de consulta já cadastrado.");
        }
        dao.cadastrar(consulta);
    }

    public List<Consulta> listar() throws SQLException {
        return dao.listar();
    }

    public Consulta buscarPorId(int id) throws SQLException {
        return dao.buscarPorId(id);
    }

    public void atualizar(Consulta consulta) throws Exception {
        if (consulta.getData() == null || consulta.getData().trim().isEmpty()) {
            throw new IllegalArgumentException("A data da consulta não pode ser vazia.");
        }
        if (consulta.getPaciente() == null || pacienteService.buscarPorId(consulta.getPaciente().getId()) == null) {
            throw new IllegalArgumentException("Paciente inválido ou não encontrado.");
        }
        if (consulta.getMedico() == null || medicoService.buscarPorId(consulta.getMedico().getId()) == null) {
            throw new IllegalArgumentException("Médico inválido ou não encontrado.");
        }
        if (dao.buscarPorId(consulta.getId()) == null) {
            throw new IllegalArgumentException("Consulta não encontrada para atualização.");
        }
        dao.atualizar(consulta);
    }

    public void remover(int id) throws SQLException {
        dao.remover(id);
    }
}
