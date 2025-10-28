package br.edu.fatecgru.model;

public class Matricula {

	private int idMatricula;
	private int fk_aluno_RGM;
	private int fk_curso_idCurso;
	
// construtores -----------------------------------------------------------------------------
	
	public Matricula() {}

	public Matricula(int idMatricula, int alunoRGM, int idCurso) {
		super();
		this.idMatricula = idMatricula;
		this.fk_aluno_RGM = alunoRGM;
		this.fk_curso_idCurso = idCurso;
	}

// getters e setters -------------------------------------------------------------------------

	public int getIdMatricula() {
		return idMatricula;
	}

	public void setIdMatricula(int idMatricula) {
		this.idMatricula = idMatricula;
	}

	public int getfkAlunoRGM() {
		return fk_aluno_RGM;
	}

	public void setfkAlunoRGM(int alunoRGM) {
		this.fk_aluno_RGM = alunoRGM;
	}

	public int getfkIdCurso() {
		return fk_curso_idCurso;
	}

	public void setfkIdCurso(int idCurso) {
		this.fk_curso_idCurso = idCurso;
	}
	
}
