package model;

import java.time.LocalDate;
import java.util.List;

public class Receita {
	private int id;
	private int idConsulta;
	private LocalDate dtEmissao;
	private int validade;
	private String observacoes;
	private List<ItemReceita> itens;

	// campos desnormalizados para exibição
	private String nomePaciente;
	private String nomeProfissional;

	public Receita() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdConsulta() {
		return idConsulta;
	}

	public void setIdConsulta(int idConsulta) {
		this.idConsulta = idConsulta;
	}

	public LocalDate getDtEmissao() {
		return dtEmissao;
	}

	public void setDtEmissao(LocalDate dtEmissao) {
		this.dtEmissao = dtEmissao;
	}

	public int getValidade() {
		return validade;
	}

	public void setValidade(int validade) {
		this.validade = validade;
	}

	public String getObservacoes() {
		return observacoes;
	}

	public void setObservacoes(String observacoes) {
		this.observacoes = observacoes;
	}

	public List<ItemReceita> getItens() {
		return itens;
	}

	public void setItens(List<ItemReceita> itens) {
		this.itens = itens;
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
		return "Receita [id=" + id
			   + ", paciente=" + nomePaciente
			   + ", profissional=" + nomeProfissional
			   + ", emissao=" + dtEmissao + "]";
	}
}