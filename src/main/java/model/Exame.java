package model;

import java.time.LocalDate;

public class Exame {
	private int id;
	private int idTipoExame;
	private int idConsulta;
	private String descricao;
	private String resultado;
	private LocalDate dtResultado;
	private String status;
	
	// campos desnormalizados para exibição
	private String nomeTipoExame;
	
	public Exame() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}
	
	public int getIdTipoExame() {
		return idTipoExame;
	}

	public void setIdTipoExame(int idTipoExame) {
		this.idTipoExame = idTipoExame;
	}

	public int getIdConsulta() {
		return idConsulta;
	}

	public void setIdConsulta(int idConsulta) {
		this.idConsulta = idConsulta;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public String getResultado() {
		return resultado;
	}

	public void setResultado(String resultado) {
		this.resultado = resultado;
	}

	public LocalDate getDtResultado() {
		return dtResultado;
	}

	public void setDtResultado(LocalDate dtResultado) {
		this.dtResultado = dtResultado;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	
	public String getNomeTipoExame() {
		return nomeTipoExame;
	}

	public void setNomeTipoExame(String nomeTipoExame) {
		this.nomeTipoExame = nomeTipoExame;
	}

	@Override
	public String toString() {
		return "Exame [id=" + id
			   + ", tipo=" + nomeTipoExame
			   + ", resultado=" + resultado
			   + ", status=" + status + "]";
	}
}