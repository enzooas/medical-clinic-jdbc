package model;

import java.time.LocalDate;

public class Prontuario {
	private int id;
	private int idPaciente;
	private LocalDate dtAbertura;
	private String observacoes;
	
	// campos desnormalizados para exibição
	private String nomePaciente;
	
	public Prontuario() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdPaciente() {
		return idPaciente;
	}

	public void setIdPaciente(int idPaciente) {
		this.idPaciente = idPaciente;
	}

	public LocalDate getDtAbertura() {
		return dtAbertura;
	}

	public void setDtAbertura(LocalDate dtAbertura) {
		this.dtAbertura = dtAbertura;
	}

	public String getObservacoes() {
		return observacoes;
	}

	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}

	public String getNomePaciente() {
		return nomePaciente;
	}

	public void setNomePaciente(String nomePaciente) {
		this.nomePaciente = nomePaciente;
	}

	@Override
	public String toString() {
		return "Prontuario [id=" + id
				+ ", nomePaciente=" + nomePaciente
				+ ", dtAbertura=" + dtAbertura
				+ ", observacoes=" + observacoes + "]";
	}
}
