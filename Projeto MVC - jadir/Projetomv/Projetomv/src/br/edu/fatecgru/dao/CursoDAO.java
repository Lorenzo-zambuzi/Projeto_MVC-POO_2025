package br.edu.fatecgru.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import br.edu.fatecgru.model.Curso;
import br.edu.fatecgru.util.ConnectionFactory;

public class CursoDAO {
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	private Curso curso; 
	
	public CursoDAO() throws Exception{
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e1) {
			throw new Exception("erro: \n" + e1.getMessage());
		}
	}
	
	
// salvar Curso ------------------------------------------------------------------------------
	public void salvarCurso(Curso curso) throws Exception {
		if (curso == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQL = "INSERT INTO curso (IdCurso, Nome_Curso, Campus, Periodo) "
					+ "values (?, ?, ?, ?)";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, curso.getIdCurso());
			ps.setString(2, curso.getNomeCurso());
			ps.setString(3, curso.getCampus());
			ps.setString(4, curso.getPeriodo());
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
// Listar todos os Cursos --------------------------------------------------------------------

	public List todosCursos() throws Exception {
		try {
			conn = this.conn;
			ps = conn.prepareStatement("SELECT * FROM curso");
			rs = ps.executeQuery();
			List<Curso> list = new ArrayList<Curso>();
			while (rs.next()) {
				int idCurso = rs.getInt("idcurso");
				String nomeCurso = rs.getString("nome_curso");
				String campus = rs.getString("campus");
				String periodo = rs.getString("periodo");
				list.add(new Curso(idCurso, nomeCurso, campus, periodo));
			}
			return list;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}
	}
	
	
// consultar Curso --------------------------------------------------------------------
	public Curso consultaCurso(Curso curso) throws Exception {
		try {
			String SQL = "SELECT * FROM curso WHERE IdCurso=?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, curso.getIdCurso());
			rs = ps.executeQuery();
			Curso c = new Curso();
			while (rs.next()) {
				int IdCurso = rs.getInt("IdCurso");
				String nome_Curso = rs.getString("Nome_Curso");
				String campus = rs.getString("Campus");
				String periodo = rs.getString("Periodo");
				c = new Curso(IdCurso, nome_Curso, campus, periodo);
			}
			return c;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}
	}
	
// alterar Curso --------------------------------------------------------------------
	public void alterarCurso(Curso curso) throws Exception {
		if (curso == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			
			String SQLa = "UPDATE curso SET nome_curso=?, campus=?, periodo=? WHERE IdCurso=?";
			ps = conn.prepareStatement(SQLa);
			ps.setString(1, curso.getNomeCurso());
			ps.setString(2, curso.getCampus());
			ps.setString(3, curso.getPeriodo());
			ps.setInt(4, curso.getIdCurso());
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
// Excluir Curso --------------------------------------------------------------------
	
	public void excluirCurso(Curso curso) throws Exception{
		
		if(curso == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			
			String SQLm = "DELETE FROM matrícula WHERE fk_curso_idcurso=?";
			ps = conn.prepareStatement(SQLm);
			ps.setInt(1, curso.getIdCurso());
			ps.executeUpdate();
			String SQLa = "DELETE FROM disciplina WHERE fk_curso_idcurso=?";
			ps = conn.prepareStatement(SQLa);
			ps.setInt(1, curso.getIdCurso());
			ps.executeUpdate();
			String SQLc = "DELETE FROM curso WHERE IdCurso=?";
			ps = conn.prepareStatement(SQLc);
			ps.setInt(1, curso.getIdCurso());
			ps.executeUpdate();
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
// Consultar nome do curso ----------------------------------------------------------------------------------------------------------------------------------------
 
	public Curso consultaCurso(int id) throws Exception {
		try {
			String SQL = "SELECT * FROM curso WHERE IdCurso=?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, id);
			rs = ps.executeQuery();
			Curso a = new Curso();
			while (rs.next()) {
				String nome = rs.getString("Nome_Curso");
				String periodo = rs.getString("periodo");
				a =new Curso(id, nome, "", periodo);
			}
			return a;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} // não vou encerrar a conexão porque vou isso em um loop, tendo que chamar o método abaixo para fazer isso separadamente
	}
	
// criar um vetor com os NOMES dos cursos
	public Vector cursoVetorNomes() throws Exception {
		try {
	
			conn = this.conn;
			ps = conn.prepareStatement("SELECT * FROM curso");
			rs = ps.executeQuery();
			Vector vetor = new Vector();
			vetor.addElement("Não definido");
			while (rs.next()) {
				String nomeCurso = rs.getString("nome_curso");
				vetor.addElement(nomeCurso);
			}
			return vetor;
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}

	
// criar um vetor com os Index dos cursos
	public Vector cursoVetorIndex() throws Exception {
		try {
	
			conn = this.conn;
			ps = conn.prepareStatement("SELECT * FROM curso");
			rs = ps.executeQuery();
			Vector vetor = new Vector();
			vetor.addElement("0");
			while (rs.next()) {
				int idcurso = rs.getInt("idcurso");
				vetor.addElement(String.valueOf(idcurso));
			}
			return vetor;
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
	
}
