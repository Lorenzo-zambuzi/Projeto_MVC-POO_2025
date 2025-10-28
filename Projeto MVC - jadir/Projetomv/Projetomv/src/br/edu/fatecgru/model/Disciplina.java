package br.edu.fatecgru.model;

public class Disciplina {
	
	private int idDisciplina;
	private String nomeDisciplina;
	private int fk_curso_idCurso;
	
// construtores -----------------------------------------------------------------------------

	public Disciplina() {}

	public Disciplina(int idDisciplina, String nomeDidciplina, int idCurso) {
		super();
		this.idDisciplina = idDisciplina;
		this.nomeDisciplina = nomeDidciplina;
		this.fk_curso_idCurso = idCurso;
	}

	
// getters e setters -------------------------------------------------------------------------
	
	public int getIdDisciplina() {
		return idDisciplina;
	}

	public void setIdDisciplina(int idDisciplina) {
		this.idDisciplina = idDisciplina;
	}

	public String getNomeDisciplina() {
		return nomeDisciplina;
	}

	public void setNomeDisciplina(String nomeDisciplina) {
		this.nomeDisciplina = nomeDisciplina;
	}

	public int getfk_curso_idCurso() {
		return fk_curso_idCurso;
	}

	public void setfk_curso_idCurso(int idCurso) {
		this.fk_curso_idCurso = idCurso;
	}
	

}
