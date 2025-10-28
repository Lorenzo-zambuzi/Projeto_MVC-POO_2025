package br.edu.fatecgru.model;

public class Curso {
	
	private int idCurso;
	private String nomeCurso;
	private String campus;
	private String periodo;
	
// construtores -----------------------------------------------------------------------------
	
	public Curso(){}
	
	public Curso(int idCurso, String nomeCurso, String campus, String periodo) {
		super();
		this.idCurso = idCurso;
		this.nomeCurso = nomeCurso;
		this.campus = campus;
		this.periodo = periodo;
	}

// getters e setters -------------------------------------------------------------------------
	
	public int getIdCurso() {
		return idCurso;
	}

	public void setIdCurso(int idCurso) {
		this.idCurso = idCurso;
	}

	public String getNomeCurso() {
		return nomeCurso;
	}

	public void setNomeCurso(String nomeCurso) {
		this.nomeCurso = nomeCurso;
	}

	public String getCampus() {
		return campus;
	}

	public void setCampus(String campus) {
		this.campus = campus;
	}

	public String getPeriodo() {
		return periodo;
	}

	public void setPeriodo(String periodo) {
		this.periodo = periodo;
	}

}
