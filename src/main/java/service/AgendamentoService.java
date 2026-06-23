package service;

import java.sql.SQLException;
import java.util.List;

import dao.AgendamentoDAO;
import model.Agendamento;

public class AgendamentoService {

    private final AgendamentoDAO agendamentoDAO;

    public AgendamentoService() {
        this.agendamentoDAO = new AgendamentoDAO();
    }

    public List<Agendamento> listarTodos() throws SQLException {
        return agendamentoDAO.listarTodos();
    }
    
    public Agendamento buscarPorId(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        return agendamentoDAO.buscarPorId(id);
    }

    public int cadastrar(Agendamento agendamento) throws SQLException {
        validarAgendamento(agendamento);
        return agendamentoDAO.inserir(agendamento);
    }

    public void atualizar(Agendamento agendamento) throws SQLException {
        if (agendamento.getId() <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        validarAgendamento(agendamento);
        agendamentoDAO.atualizar(agendamento);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        agendamentoDAO.excluir(id);
    }

    private void validarAgendamento(Agendamento agendamento) {

        if (agendamento == null) {
            throw new IllegalArgumentException("Agendamento não pode ser nulo.");
        }

        if (agendamento.getIdPaciente() <= 0) {
            throw new IllegalArgumentException("Paciente obrigatório.");
        }

        if (agendamento.getIdProfissional() <= 0) {
            throw new IllegalArgumentException("Profissional obrigatório.");
        }

        if (agendamento.getIdColaborador() <= 0) {
            throw new IllegalArgumentException("Colaborador obrigatório.");
        }

        if (agendamento.getDataHora() == null) {
            throw new IllegalArgumentException("Data e hora obrigatórias.");
        }

        if (agendamento.getStatus() == null || agendamento.getStatus().isBlank()) {
            throw new IllegalArgumentException("Status obrigatório.");
        }
    }
}