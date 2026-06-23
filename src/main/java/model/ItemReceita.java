package model;

public class ItemReceita {
	private int id;
	private int idReceita;
	private int idMedicamento;
	private String posologia;
	private int quantidade;
	
	// campos desnormalizados para exibição
	private String nomeMedicamento;
	private String concentracao;
	private String formaFarm;

	public ItemReceita() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getIdReceita() {
		return idReceita;
	}

	public void setIdReceita(int idReceita) {
		this.idReceita = idReceita;
	}

	public int getIdMedicamento() {
		return idMedicamento;
	}

	public void setIdMedicamento(int idMedicamento) {
		this.idMedicamento = idMedicamento;
	}

	public String getPosologia() {
		return posologia;
	}

	public void setPosologia(String posologia) {
		this.posologia = posologia;
	}

	public int getQuantidade() {
		return quantidade;
	}

	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	
	public String getNomeMedicamento() {
		return nomeMedicamento;
	}

	public void setNomeMedicamento(String nomeMedicamento) {
		this.nomeMedicamento = nomeMedicamento;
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
		return "ItemReceita [medicamento=" + nomeMedicamento
				+ ", posologia=" + posologia
				+ ", quantidade=" + quantidade + "]";
	}
}