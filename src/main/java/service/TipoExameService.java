package service;

import java.sql.SQLException;
import java.util.List;

import dao.TipoExameDAO;
import model.TipoExame;

public class TipoExameService {

	private final TipoExameDAO tipoExameDAO;

	public TipoExameService() {
		this.tipoExameDAO = new TipoExameDAO();
	}
	
	public List<TipoExame> listarTodos() throws SQLException {
        return tipoExameDAO.listarTodos();
    }
	
	public TipoExame buscarPorId(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		return tipoExameDAO.buscarPorId(id);
	}
	
	public int cadastrar(TipoExame tipoExame) throws SQLException {
		validarTipoExame(tipoExame);
		return tipoExameDAO.inserir(tipoExame);
	}

	public void atualizar(TipoExame tipoExame) throws SQLException {
		if (tipoExame.getId() <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		validarTipoExame(tipoExame);
		tipoExameDAO.atualizar(tipoExame);
	}
	
	public void excluir(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		tipoExameDAO.excluir(id);
	}
	
	private void validarTipoExame(TipoExame tipoExame) {
		
		if (tipoExame == null) {
			throw new IllegalArgumentException("Tipo do exame não pode ser nulo.");
		}
		
		if (tipoExame.getNome() == null || tipoExame.getNome().isBlank()) {
		    throw new IllegalArgumentException("Nome obrigatório.");
		}
	}
}
