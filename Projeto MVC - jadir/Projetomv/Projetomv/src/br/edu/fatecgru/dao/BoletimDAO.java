package br.edu.fatecgru.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.edu.fatecgru.model.Aluno;
import br.edu.fatecgru.model.Boletim;
import br.edu.fatecgru.model.Curso;
import br.edu.fatecgru.model.Matricula;
import br.edu.fatecgru.util.ConnectionFactory;

public class BoletimDAO {
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	private Boletim boletim; 
	
	public BoletimDAO() throws Exception{
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e1) {
			throw new Exception("erro: \n" + e1.getMessage());
		}
	}
	
	/*
	 * só para lembrar das variavéis do Boletim
	private String semestre;
	private int faltas;
	private float notas;
	private int fk_aluno_RGM;
	private int fk_disciplina_idDisciplina;*/
	
	
// salvar Boletim ------------------------------------------------------------------------------
	public void salvarBoletim(Boletim boletim) throws Exception {
		if (boletim == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			
			String SQLa = "INSERT INTO Boletim (semestre, faltas, notas, fk_aluno_rgm, fk_disciplina_idDisciplina) values (?, ?, ?,?,?)";
			ps = conn.prepareStatement(SQLa);
			ps.setString(1, boletim.getSemestre());
			ps.setInt(2, boletim.getFaltas());
			ps.setFloat(3, boletim.getNota());
			ps.setInt(4, boletim.getfkAlunoRGM());
			ps.setInt(5, boletim.getfkIdDisciplina());
			ps.executeUpdate();
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
// Listar todos os boletins ----------------------------------------------------------------------------------------------------------------------------------------
	
		public List todosBoletins() throws Exception {
			try {
				conn = this.conn;
				ps = conn.prepareStatement("SELECT * FROM boletim");
				rs = ps.executeQuery();
				List<Boletim> listB = new ArrayList<Boletim>();
				while (rs.next()) {
					String Semestre = rs.getString("Semestre");
					int Faltas = rs.getInt("Faltas");
					float Notas = rs.getFloat("Notas");
					int fk_Aluno_RGM = rs.getInt("fk_Aluno_RGM");
					int fk_Disciplina_IdDisciplina = rs.getInt("fk_Disciplina_IdDisciplina");
					listB.add(new Boletim(Semestre, Faltas, Notas, fk_Aluno_RGM, fk_Disciplina_IdDisciplina));
				}
				return listB;
			} catch (SQLException sqle) {
				throw new Exception(sqle);
			} finally {
				ConnectionFactory.closeConnection(conn, ps, rs);
			}
		}
	
// Consultar Boletim do ALuno.............................................
	
	public Boletim consultaBoletim(Boletim boletim) throws Exception {
		try {
			String SQL = "SELECT * FROM boletim WHERE fk_Aluno_RGM=? AND fk_Disciplina_IdDisciplina=?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, boletim.getfkAlunoRGM());
			ps.setInt(2, boletim.getfkIdDisciplina()); // como disciplina tbm é chave, é preciso colocar ela na string sql tbm
			rs = ps.executeQuery();
			Boletim b = new Boletim();
			while (rs.next()) {
				String Semestre = rs.getString("Semestre");
				int Faltas = rs.getInt("Faltas");
				float Notas = rs.getFloat("Notas");
				int fk_Aluno_RGM = rs.getInt("fk_Aluno_RGM");
				int fk_Disciplina_IdDisciplina = rs.getInt("fk_Disciplina_IdDisciplina");
				b =new Boletim(Semestre, Faltas, Notas, fk_Aluno_RGM, fk_Disciplina_IdDisciplina);
			}
			return b;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}
	}
	
// Alterar Boletim do Aluno....................
	
	public void alterarBoletim(Boletim boletim) throws Exception {
		if (boletim == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			
			String SQLa = "UPDATE boletim SET semestre=?, faltas=?, notas=? WHERE fk_aluno_rgm=? AND fk_disciplina_idDisciplina=?";
			ps = conn.prepareStatement(SQLa);
			ps.setString(1, boletim.getSemestre());
			ps.setInt(2, boletim.getFaltas());
			ps.setFloat(3, boletim.getNota());
			ps.setInt(4, boletim.getfkAlunoRGM());
			ps.setInt(5, boletim.getfkIdDisciplina());
			ps.executeUpdate();
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
	
// Excluir dados do Aluno ----------------------------------------------------------------------------------------------------------------------------------------
		
		public void excluirBoletim(Boletim boletim) throws Exception{
			
			if(boletim == null)
				throw new Exception("O valor passado nao pode ser nulo");
			try {
				
				String SQLm = "DELETE FROM boletim WHERE fk_Aluno_RGM=? AND fk_Disciplina_IdDisciplina=?";
				ps = conn.prepareStatement(SQLm);
				ps.setInt(1, boletim.getfkAlunoRGM());
				ps.setInt(2, boletim.getfkIdDisciplina());
				ps.executeUpdate();
			} catch (SQLException sqle) {
				throw new Exception("Erro ao inserir dados " + sqle);
			} finally {
				ConnectionFactory.closeConnection(conn, ps);
			}
		}
		
// Listar todos os alunos ----------------------------------------------------------------------------------------------------------------------------------------
	
	public List pesquisarBoletins(int rgm, int iddisciplina, String semestre ) throws Exception {
		try {
			conn = this.conn;
			String SQL = "SELECT * FROM boletim WHERE fk_aluno_rgm=?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, rgm);
			//int n = 1;
			/*if(iddisciplina != 0) {
				semestre.concat(", fk_disciplina_iddisciplina=?");
				n++;
				ps.setInt(n, iddisciplina);
			}
			if(semestre != null || semestre != "") {
				semestre.concat(", semestre=?");
				n++;
				ps.setString(n, semestre);
			}		*/	
			rs = ps.executeQuery();
			List<Boletim> listB = new ArrayList<Boletim>();
			while (rs.next()) {
				String Semestre = rs.getString("Semestre");
				int Faltas = rs.getInt("Faltas");
				float Notas = rs.getFloat("Notas");
				int fk_Aluno_RGM = rs.getInt("fk_Aluno_RGM");
				int fk_Disciplina_IdDisciplina = rs.getInt("fk_Disciplina_IdDisciplina");
				listB.add(new Boletim(Semestre, Faltas, Notas, fk_Aluno_RGM, fk_Disciplina_IdDisciplina));
			}
			return listB;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}
	}

}
