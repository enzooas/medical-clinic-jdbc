package service;

import java.sql.SQLException;
import java.util.List;

import dao.PacienteDAO;
import model.Paciente;

public class PacienteService {

    private final PacienteDAO pacienteDAO;

    public PacienteService() {
        this.pacienteDAO = new PacienteDAO();
    }

    public List<Paciente> listarTodos() throws SQLException {
        return pacienteDAO.listarTodos();
    }

    public Paciente buscarPorId(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        return pacienteDAO.buscarPorId(id);
    }

    public int cadastrar(Paciente paciente) throws SQLException {
        validarPaciente(paciente);
        return pacienteDAO.inserir(paciente);
    }

    public void atualizar(Paciente paciente) throws SQLException {
        if (paciente.getId() <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        validarPaciente(paciente);
        pacienteDAO.atualizar(paciente);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        pacienteDAO.excluir(id);
    }

    private void validarPaciente(Paciente paciente) {

        if (paciente == null) {
            throw new IllegalArgumentException("Paciente não pode ser nulo.");
        }

        if (paciente.getNome() == null || paciente.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório.");
        }

        if (paciente.getCpf() == null || paciente.getCpf().isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório.");
        }
    }
}