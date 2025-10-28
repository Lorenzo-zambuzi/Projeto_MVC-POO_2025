package br.edu.fatecgru.dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import br.edu.fatecgru.model.Disciplina;
import br.edu.fatecgru.util.ConnectionFactory;

public class DisciplinaDAO {
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	private Disciplina disciplina; 
	
	public DisciplinaDAO() throws Exception{
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e1) {
			throw new Exception("erro: \n" + e1.getMessage());
		}
	}
	
	/*
	 * só para lembrar das váriaveis da classe disciplina
	private int idDisciplina;
	private String nomeDidciplina;
	private int fk_curso_idCurso;*/
	
	
// salvar Disciplina ------------------------------------------------------------------------------
	public void salvarDisciplina(Disciplina disciplina) throws Exception {
		if (disciplina == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			
			String SQLa = "INSERT INTO disciplina (idDisciplina, Nome_Disciplina, fk_curso_idCurso) values (?, ?, ?)";
			ps = conn.prepareStatement(SQLa);
			ps.setInt(1, disciplina.getIdDisciplina());
			ps.setString(2, disciplina.getNomeDisciplina());
			ps.setInt(3, disciplina.getfk_curso_idCurso());
			ps.executeUpdate();
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
//Listar disciplinas...........................................................................
	public List todasDisciplinas() throws Exception {
		try {
			conn = this.conn;
			ps = conn.prepareStatement("SELECT * FROM disciplina");
			rs = ps.executeQuery();
			List<Disciplina> list = new ArrayList<Disciplina>();
			while (rs.next()) {
				int idDisciplina = rs.getInt("idDisciplina");
				String Nome_Disciplina = rs.getString("Nome_Disciplina");
				int fk_Curso_IdCurso = rs.getInt("fk_Curso_IdCurso");
				list.add(new Disciplina(idDisciplina, Nome_Disciplina, fk_Curso_IdCurso));
			}
			return list;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}
	}
	
// Consultar Disciplina............................................................................
	public Disciplina consultaDisciplina(Disciplina disciplina) throws Exception {
		try {
			String SQL = "SELECT * FROM disciplina WHERE IdDisciplina=?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, disciplina.getIdDisciplina());
			rs = ps.executeQuery();
			Disciplina d = new Disciplina();
			while (rs.next()) {
				int IdDisciplina = rs.getInt("IdDisciplina");
				String Nome_Disciplina = rs.getString("Nome_Disciplina");
				int fk_Curso_IdCurso = rs.getInt("fk_Curso_IdCurso");
				d =new Disciplina(IdDisciplina, Nome_Disciplina, fk_Curso_IdCurso);
			}
			return d;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}
	}
	
// Alterar Disciplina..............................................................................
	public void alterarDisciplina(Disciplina disciplina) throws Exception {
		if (disciplina == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			String SQLa = "UPDATE disciplina SET Nome_Disciplina=?, fk_Curso_IdCurso=? WHERE IdDisciplina=?";
			ps = conn.prepareStatement(SQLa);
			ps.setString(1, disciplina.getNomeDisciplina());
			ps.setInt(2, disciplina.getfk_curso_idCurso());
			ps.setInt(3, disciplina.getIdDisciplina());
			ps.executeUpdate();
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
//Excluir Disciplina..............................................................................
	public void excluirDisciplina(Disciplina disciplina) throws Exception{
		
		if(disciplina == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			
			String SQLm = "DELETE FROM disciplina WHERE IdDisciplina=?";
			ps = conn.prepareStatement(SQLm);
			ps.setInt(1, disciplina.getIdDisciplina());
			ps.executeUpdate();
			String SQLa = "DELETE FROM boletim WHERE fk_Disciplina_IdDisciplina=?";
			ps = conn.prepareStatement(SQLa);
			ps.setInt(1, disciplina.getIdDisciplina());
			ps.executeUpdate();
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	
	}
	
// Consultar nome da discipllina ----------------------------------------------------------------------------------------------------------------------------------------
	 
	public Disciplina consultaDisciplina(int id) throws Exception {
		try {
			String SQL = "SELECT * FROM disciplina WHERE  IdDisciplina=?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, id);
			rs = ps.executeQuery();
			Disciplina a = new Disciplina();
			while (rs.next()) {
				String nome = rs.getString("nome_disciplina");
				a =new Disciplina(id, nome, 0);
			}
			return a;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		}  // eu não vou encerrar a conxão porque vou usar isso em um loop
	}
// fechar conexão ------------------------------------------------------------------------------------------------------------------------------------------------

	public void fecharConexao() throws Exception {
		ConnectionFactory.closeConnection(conn, ps, rs);
	}
	
// criar um vetor com os NOMES das disciplinas
	public Vector disciplinaVetorNomes() throws Exception {
		try {

			conn = this.conn;
			ps = conn.prepareStatement("SELECT * FROM disciplina");
			rs = ps.executeQuery();
			Vector vetor = new Vector();
			vetor.addElement("Não definido");
			while (rs.next()) {
				String nomeDisciplina = rs.getString("Nome_Disciplina");
				vetor.addElement(nomeDisciplina);
			}
			return vetor;
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		}
	}

// criar um vetor com os Index das disciplinas
	public Vector disciplinaVetorIndex() throws Exception {
		try {

			conn = this.conn;
			ps = conn.prepareStatement("SELECT * FROM disciplina");
			rs = ps.executeQuery();
			Vector vetor = new Vector();
			vetor.addElement("0");
			while (rs.next()) {
				int IdDisciplina = rs.getInt("IdDisciplina");
				vetor.addElement(String.valueOf(IdDisciplina));
			}
			return vetor;
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	

}
