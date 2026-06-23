package service;

import java.sql.SQLException;
import java.util.List;

import dao.EspecialidadeDAO;
import model.Especialidade;

public class EspecialidadeService {

	private final EspecialidadeDAO especialidadeDAO;

	public EspecialidadeService() {
		this.especialidadeDAO = new EspecialidadeDAO();
	}
	
	public List<Especialidade> listarTodos() throws SQLException {
	    return especialidadeDAO.listarTodos();
	}
	
	public Especialidade buscarPorId(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		return especialidadeDAO.buscarPorId(id);
	}
	
	public int cadastrar(Especialidade especialidade) throws SQLException {
		validarEspecialidade(especialidade);
		return especialidadeDAO.inserir(especialidade);
	}

	public void atualizar(Especialidade especialidade) throws SQLException {
		if (especialidade.getId() <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		validarEspecialidade(especialidade);
		especialidadeDAO.atualizar(especialidade);
	}
	
	public void excluir(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		especialidadeDAO.excluir(id);
	}
	
	private void validarEspecialidade(Especialidade especialidade) {
		
		if (especialidade == null) {
			throw new IllegalArgumentException("Especialidade não pode ser nula.");
		}
		
		if (especialidade.getNome() == null || especialidade.getNome().isBlank()) {
		    throw new IllegalArgumentException("Nome obrigatório.");
		}
	}
}
