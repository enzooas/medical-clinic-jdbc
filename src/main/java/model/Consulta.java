package model;

import java.time.LocalDateTime;

public class Consulta {
	private int id;
	private int idAgendamento;
	private int idProntuario;
	private LocalDateTime dtConsulta;
	private String anamnese;
	private String diagnostico;
	private String tratamento;
	private String observacoes;

	// campos desnormalizados para exibição
	private String nomePaciente;
	private String nomeProfissional;

	public Consulta() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdAgendamento() {
		return idAgendamento;
	}

	public void setIdAgendamento(int idAgendamento) {
		this.idAgendamento = idAgendamento;
	}

	public int getIdProntuario() {
		return idProntuario;
	}

	public void setIdProntuario(int idProntuario) {
		this.idProntuario = idProntuario;
	}

	public LocalDateTime getDtConsulta() {
		return dtConsulta;
	}

	public void setDtConsulta(LocalDateTime dtConsulta) {
		this.dtConsulta = dtConsulta;
	}

	public String getAnamnese() {
		return anamnese;
	}

	public void setAnamnese(String anamnese) {
		this.anamnese = anamnese;
	}

	public String getDiagnostico() {
		return diagnostico;
	}

	public void setDiagnostico(String diagnostico) {
		this.diagnostico = diagnostico;
	}

	public String getTratamento() {
		return tratamento;
	}

	public void setTratamento(String tratamento) {
		this.tratamento = tratamento;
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

	public String getNomeProfissional() {
		return nomeProfissional;
	}

	public void setNomeProfissional(String nomeProfissional) {
		this.nomeProfissional = nomeProfissional;
	}

	@Override
	public String toString() {
	    return id + " - "
	            + nomePaciente
	            + " | "
	            + nomeProfissional
	            + " | "
	            + dtConsulta;
	}
}