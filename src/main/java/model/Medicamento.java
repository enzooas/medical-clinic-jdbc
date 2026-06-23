package model;

public class Medicamento {
	private int id;
	private String nome;
	private String principioAtivo;
	private String concentracao;
	private String formaFarm;
	
	public Medicamento() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getPrincipioAtivo() {
		return principioAtivo;
	}

	public void setPrincipioAtivo(String principioAtivo) {
		this.principioAtivo = principioAtivo;
	}

	public String getConcentracao() {
		return concentracao;
	}

	public void setConcentracao(String concentracao) {
		this.concentracao = concentracao;
	}

	public String getFormaFarm() {
		return formaFarm;
	}

	public void setFormaFarm(String formaFarm) {
		this.formaFarm = formaFarm;
	}

	@Override
	public String toString() {
		return nome + " - " + concentracao;
	}
}
