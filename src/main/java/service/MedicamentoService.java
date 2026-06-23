package service;

import java.sql.SQLException;
import java.util.List;

import dao.MedicamentoDAO;
import model.Medicamento;


public class MedicamentoService {
	
	private final MedicamentoDAO medicamentoDAO;

	public MedicamentoService() {
		this.medicamentoDAO = new MedicamentoDAO();
	}
	
	public List<Medicamento> listarTodos() throws SQLException {
	    return medicamentoDAO.listarTodos();
	}
	
	public Medicamento buscarPorId(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		return medicamentoDAO.buscarPorId(id);
	}
	
	public int cadastrar(Medicamento medicamento) throws SQLException {
		validarMedicamento(medicamento);
		return medicamentoDAO.inserir(medicamento);
	}

	public void atualizar(Medicamento medicamento) throws SQLException {
		if (medicamento.getId() <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		validarMedicamento(medicamento);
		medicamentoDAO.atualizar(medicamento);
	}
	
	public void excluir(int id) throws SQLException {
		if (id <= 0) {
			throw new IllegalArgumentException("ID inválido.");
		}
		medicamentoDAO.excluir(id);
	}
	
	private void validarMedicamento(Medicamento medicamento) {

	    if (medicamento == null) {
	        throw new IllegalArgumentException("Medicamento não pode ser nulo.");
	    }

	    if (medicamento.getNome() == null || medicamento.getNome().isBlank()) {
	        throw new IllegalArgumentException("Nome obrigatório.");
	    }

	    if (medicamento.getPrincipioAtivo() == null || medicamento.getPrincipioAtivo().isBlank()) {
	        throw new IllegalArgumentException("Princípio ativo obrigatório.");
	    }

	    if (medicamento.getConcentracao() == null || medicamento.getConcentracao().isBlank()) {
	        throw new IllegalArgumentException("Concentração obrigatória.");
	    }

	    if (medicamento.getFormaFarm() == null || medicamento.getFormaFarm().isBlank()) {
	        throw new IllegalArgumentException("Forma farmacêutica obrigatória.");
	    }
	}
}
