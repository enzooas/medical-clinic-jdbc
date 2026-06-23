package service;

import java.sql.SQLException;
import java.util.List;

import dao.ExameDAO;
import model.Exame;

public class ExameService {

	private final ExameDAO exameDAO;

	public ExameService() {
		this.exameDAO = new ExameDAO();
	}

	public List<Exame> listarPorConsulta(int idConsulta) throws SQLException {
		if (idConsulta <= 0) {
			throw new IllegalArgumentException("ID da consulta inválido.");
		}
		return exameDAO.listarPorConsulta(idConsulta);
	}

	public Exame buscarPorId(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		return exameDAO.buscarPorId(id);
	}

	public int cadastrar(Exame exame) throws SQLException {
		validarExame(exame);
		return exameDAO.inserir(exame);
	}

	public void atualizar(Exame exame) throws SQLException {
		if (exame.getId() <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		validarExame(exame);
		exameDAO.atualizar(exame);
	}

	public void excluir(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		exameDAO.excluir(id);
	}

	private void validarExame(Exame exame) {

		if (exame == null) {
			throw new IllegalArgumentException("Exame não pode ser nulo.");
		}

		if (exame.getIdTipoExame() <= 0) {
			throw new IllegalArgumentException("Tipo do exame obrigatório.");
		}

		if (exame.getIdConsulta() <= 0) {
			throw new IllegalArgumentException("Consulta obrigatória.");
		}

		if (exame.getStatus() == null || exame.getStatus().isBlank()) {
		    throw new IllegalArgumentException("Status obrigatório.");
		}
	}
}