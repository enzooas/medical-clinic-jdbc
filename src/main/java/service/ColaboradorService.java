package service;

import java.sql.SQLException;
import java.util.List;

import dao.ColaboradorDAO;
import model.Colaborador;

public class ColaboradorService {

    private final ColaboradorDAO colaboradorDAO;

    public ColaboradorService() {
        this.colaboradorDAO = new ColaboradorDAO();
    }

    public List<Colaborador> listarTodos() throws SQLException {
        return colaboradorDAO.listarTodos();
    }

    public Colaborador buscarPorId(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        return colaboradorDAO.buscarPorId(id);
    }

    public int cadastrar(Colaborador colaborador) throws SQLException {
        validarColaborador(colaborador);
        return colaboradorDAO.inserir(colaborador);
    }

    public void atualizar(Colaborador colaborador) throws SQLException {
        if (colaborador.getId() <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        validarColaborador(colaborador);
        colaboradorDAO.atualizar(colaborador);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        colaboradorDAO.excluir(id);
    }

    private void validarColaborador(Colaborador colaborador) {

        if (colaborador == null) {
            throw new IllegalArgumentException("Colaborador não pode ser nulo.");
        }

        if (colaborador.getNome() == null || colaborador.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório.");
        }

        if (colaborador.getCpf() == null || colaborador.getCpf().isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório.");
        }

        if (colaborador.getTelefone() == null || colaborador.getTelefone().isBlank()) {
            throw new IllegalArgumentException("Telefone obrigatório.");
        }

        if (colaborador.getEmail() == null || colaborador.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email obrigatório.");
        }
    }
}