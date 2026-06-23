package model;

public class Profissional {
	private int id;
	private int idEspecialidade;
	private int idEndereco;
	private String nome;
	private String cpf;
	private String conselhoNum;
	private String conselhoTipo;
	private String telefone;
	private String email;
	
	// campos desnormalizados para exibição
	private String nomeEspecialidade;

	public Profissional() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public int getIdEspecialidade() {
		return idEspecialidade;
	}

	public void setIdEspecialidade(int idEspecialidade) {
		this.idEspecialidade = idEspecialidade;
	}
	
	public int getIdEndereco() {
		return idEndereco;
	}

	public void setIdEndereco(int idEndereco) {
		this.idEndereco = idEndereco;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public String getConselhoNum() {
		return conselhoNum;
	}

	public void setConselhoNum(String conselhoNum) {
		this.conselhoNum = conselhoNum;
	}

	public String getConselhoTipo() {
		return conselhoTipo;
	}

	public void setConselhoTipo(String conselhoTipo) {
		this.conselhoTipo = conselhoTipo;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getNomeEspecialidade() {
		return nomeEspecialidade;
	}

	public void setNomeEspecialidade(String nomeEspecialidade) {
		this.nomeEspecialidade = nomeEspecialidade;
	}

	@Override
	public String toString() {
	    return nome + " (" + conselhoTipo + ")" + " - " + nomeEspecialidade;
	}
}