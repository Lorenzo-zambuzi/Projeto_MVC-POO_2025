package br.edu.fatecgru.model;

public class Boletim {
	
	private String semestre;
	private int faltas;
	private float nota;
	private int fk_aluno_RGM;
	private int fk_disciplina_idDisciplina;
	
// construtores -----------------------------------------------------------------------------
	
	public Boletim(){}
	
	public Boletim(String semestre, int faltas, float nota, int alunoRGM, int fk_disciplina_idDisciplina) {
		super();
		this.semestre = semestre;
		this.faltas = faltas;
		this.nota = nota;
		this.fk_aluno_RGM = alunoRGM;
		this.fk_disciplina_idDisciplina = fk_disciplina_idDisciplina;
	}
	
// getters e setters -------------------------------------------------------------------------

	public String getSemestre() {
		return semestre; 
	}

	public void setSemestre(String semestre) {
		this.semestre = semestre;
	}

	public int getFaltas() {
		return faltas;
	}

	public void setFaltas(int faltas) {
		this.faltas = faltas;
	}

	public float getNota() {
		return nota;
	}

	public void setNota(float notas) {
		this.nota = notas;
	}

	public int getfkAlunoRGM() {
		return fk_aluno_RGM;
	}

	public void setfkAlunoRGM(int alunoRGM) {
		this.fk_aluno_RGM = alunoRGM;
	}

	public int getfkIdDisciplina() {
		return fk_disciplina_idDisciplina;
	}

	public void setfkIdDisciplina(int fk_disciplina_idDisciplina) {
		this.fk_disciplina_idDisciplina = fk_disciplina_idDisciplina;
	}
	
	
}
