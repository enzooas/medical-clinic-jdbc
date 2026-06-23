package service;

import java.sql.SQLException;
import java.util.List;

import dao.ConsultaDAO;
import model.Consulta;

public class ConsultaService {

	private final ConsultaDAO consultaDAO;

	public ConsultaService() {
		this.consultaDAO = new ConsultaDAO();
	}

	public List<Consulta> listarPorMes(int mes, int ano) throws SQLException {
		if (mes < 1 || mes > 12) {
			throw new IllegalArgumentException("Mês inválido.");
		}
		return consultaDAO.listarPorMes(mes, ano);
	}

	public List<Consulta> listarPorProntuario(int idProntuario) throws SQLException {
		if (idProntuario <= 0) {
			throw new IllegalArgumentException("ID do prontuário inválido.");
		}
		return consultaDAO.listarPorProntuario(idProntuario);
	}

	public Consulta buscarPorId(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		return consultaDAO.buscarPorId(id);
	}

	public int cadastrar(Consulta consulta) throws SQLException {
		validarConsulta(consulta);
		return consultaDAO.inserir(consulta);
	}

	public void atualizar(Consulta consulta) throws SQLException {
		if (consulta.getId() <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		validarConsulta(consulta);
		consultaDAO.atualizar(consulta);
	}

	public void excluir(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		consultaDAO.excluir(id);
	}

	private void validarConsulta(Consulta consulta) {

		if (consulta == null) {
			throw new IllegalArgumentException("Consulta não pode ser nula.");
		}

		if (consulta.getIdAgendamento() <= 0) {
			throw new IllegalArgumentException("Agendamento obrigatório.");
		}

		if (consulta.getIdProntuario() <= 0) {
			throw new IllegalArgumentException("Prontuário obrigatório.");
		}

		if (consulta.getDtConsulta() == null) {
			throw new IllegalArgumentException("Data da consulta obrigatória.");
		}
	}
}