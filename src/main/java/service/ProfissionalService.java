package service;

import java.sql.SQLException;
import java.util.List;

import dao.ProfissionalDAO;
import model.Profissional;

public class ProfissionalService {

    private final ProfissionalDAO profissionalDAO;

    public ProfissionalService() {
        this.profissionalDAO = new ProfissionalDAO();
    }

    public List<Profissional> listarTodos() throws SQLException {
        return profissionalDAO.listarTodos();
    }

    public Profissional buscarPorId(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        return profissionalDAO.buscarPorId(id);
    }

    public int cadastrar(Profissional profissional) throws SQLException {
        validarProfissional(profissional);
        return profissionalDAO.inserir(profissional);
    }

    public void atualizar(Profissional profissional) throws SQLException {
        if (profissional.getId() <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        validarProfissional(profissional);
        profissionalDAO.atualizar(profissional);
    }

    public void excluir(int id) throws SQLException {
        if (id <= 0) {
            throw new IllegalArgumentException("ID inválido.");
        }
        profissionalDAO.excluir(id);
    }

    private void validarProfissional(Profissional profissional) {

        if (profissional == null) {
            throw new IllegalArgumentException("Profissional não pode ser nulo.");
        }

        if (profissional.getIdEspecialidade() <= 0) {
            throw new IllegalArgumentException("Especialidade obrigatória.");
        }
        
        if (profissional.getNome() == null || profissional.getNome().isBlank()) {
            throw new IllegalArgumentException("Nome obrigatório.");
        }

        if (profissional.getCpf() == null || profissional.getCpf().isBlank()) {
            throw new IllegalArgumentException("CPF obrigatório.");
        }

        if (profissional.getTelefone() == null || profissional.getTelefone().isBlank()) {
            throw new IllegalArgumentException("Telefone obrigatório.");
        }

        if (profissional.getEmail() == null || profissional.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email obrigatório.");
        }

        if (profissional.getConselhoTipo() == null || profissional.getConselhoTipo().isBlank()) {
            throw new IllegalArgumentException("Tipo do conselho obrigatório.");
        }

        if (profissional.getConselhoNum() == null || profissional.getConselhoNum().isBlank()) {
            throw new IllegalArgumentException("Número do conselho obrigatório.");
        }
    }
}