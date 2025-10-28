package br.edu.fatecgru.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import br.edu.fatecgru.model.Aluno;
import br.edu.fatecgru.model.Curso;
import br.edu.fatecgru.model.Matricula;
import br.edu.fatecgru.util.ConnectionFactory;

public class MatriculaDAO {
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	private Aluno aluno; 
	
	public MatriculaDAO() throws Exception{
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e1) {
			throw new Exception("erro: \n" + e1.getMessage());
		}
	}
	
	
// salvar matricula ------------------------------------------------------------------------------
	public void salvarMatricula(Matricula matricula) throws Exception {
		if (matricula == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			/*Matricula matricula = new Matricula();
			Curso curso = new Curso();*/
			String SQLa = "INSERT INTO matrícula (idmatricula, fk_aluno_rgm, fk_curso_idcurso) values (?, ?, ?)";
			ps = conn.prepareStatement(SQLa);
			ps.setInt(1, matricula.getIdMatricula());
			ps.setInt(2, matricula.getfkAlunoRGM());
			ps.setInt(3, matricula.getfkIdCurso());
			ps.executeUpdate();
			//ps.setInt(1, ((int)Math.floor(3.1415*(aluno.getRgm()))+(5*aluno.getRgm())) );
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
// Aletrar dados da matricula ----------------------------------------------------------------------------------------------------------------------------------------

		public void alterarMatricula(Matricula matricula) throws Exception {
			if (matricula == null)
				throw new Exception("O valor passado nao pode ser nulo");
			try {
				
				String SQLa = "UPDATE matrícula SET fk_Curso_IdCurso=? WHERE IdMatricula=?";
				ps = conn.prepareStatement(SQLa);
				ps.setInt(1, matricula.getfkIdCurso());
				ps.setInt(2, matricula.getIdMatricula());
				ps.executeUpdate();
				
			} catch (SQLException sqle) {
				throw new Exception("Erro ao inserir dados " + sqle);
			} finally {
				ConnectionFactory.closeConnection(conn, ps);
			}
		}
// Consultar matriculas ----------------------------------------------------------------------------------------------------------------------------------------
 
		public Matricula consultaAluno(int alunorgm) throws Exception {
			try {
				String SQL = "SELECT * FROM matricula WHERE fk_Aluno_RGM=?";
				ps = conn.prepareStatement(SQL);
				ps.setInt(1, alunorgm);
				rs = ps.executeQuery();
				Matricula m = new Matricula();
				while (rs.next()) {
					int IdMatricula = rs.getInt("IdMatricula");
					int fk_Aluno_RGM = rs.getInt("fk_Aluno_RGM");
					int fk_Curso_IdCurso = rs.getInt("fk_Curso_IdCurso");
					m =new Matricula(IdMatricula, fk_Aluno_RGM, fk_Curso_IdCurso);
				}
				return m;
			} catch (SQLException sqle) {
				throw new Exception(sqle);
			} 
		}	
		
// Consultar nome do aluno ----------------------------------------------------------------------------------------------------------------------------------------
 
	public Matricula consultaMatricula(int rgm) throws Exception {
		try {
			String SQL = "SELECT * FROM matrícula WHERE fk_Aluno_RGM=?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, rgm);
			rs = ps.executeQuery();
			Matricula a = new Matricula();
			while (rs.next()) {
				int idmatricula = rs.getInt("IdMatricula");
				int idcurso = rs.getInt("fk_Curso_IdCurso");
				a =new Matricula(idmatricula, rgm, idcurso);
			}
			return a;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} 
	}
	
// encerrar conexão --------------------------------------------------------------------------------------
	
	public void encerrarConexao() throws Exception {
		ConnectionFactory.closeConnection(conn, ps, rs);
	}

	
}
