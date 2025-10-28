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

public class AlunoDAO {
	private Connection conn;
	private PreparedStatement ps;
	private ResultSet rs;
	private Aluno aluno; 
	
	public AlunoDAO() throws Exception{
		try {
			this.conn = ConnectionFactory.getConnection();
		} catch (Exception e1) {
			throw new Exception("erro: \n" + e1.getMessage());
		}
	}
	
	
// salvar aluno ------------------------------------------------------------------------------
	public void salvarAluno(Aluno aluno) throws Exception {
		if (aluno == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			
			String SQLa = "INSERT INTO aluno (RGM, nome_aluno, data_nascimento, cpf, email, endereco, municipio, uf, celular) values (?, ?, ?, ?, ?, ?, ?, ?, ?)";
			ps = conn.prepareStatement(SQLa);
			ps.setInt(1, aluno.getRgm());
			ps.setString(2, aluno.getNome());
			ps.setString(3, aluno.getDataNascimento());
			ps.setString(4, aluno.getCpf());
			ps.setString(5, aluno.getEmail());
			ps.setString(6, aluno.getEndereco());
			ps.setString(7, aluno.getMunicipio());
			ps.setString(8, aluno.getUf());
			ps.setString(9, aluno.getTelefone());
			ps.executeUpdate();
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
// Listar todos os alunos ----------------------------------------------------------------------------------------------------------------------------------------

	// por hora nós não estamos utilizando esse método, mas pode vir a ser util
	public List todosAlunos() throws Exception {
		try {
			conn = this.conn;
			ps = conn.prepareStatement("SELECT * FROM aluno");
			rs = ps.executeQuery();
			List<Aluno> list = new ArrayList<Aluno>();
			while (rs.next()) {
				int rgm = rs.getInt("rgm");
				String nome = rs.getString("nome");
				String nascimento = rs.getString("datanascimento");
				String cpf = rs.getString("cpf");
				String email = rs.getString("email");
				String endereco = rs.getString("endereco");
				String municipio = rs.getString("municipio");
				String uf = rs.getString("municipio");
				String celular = rs.getString("celular");
				list.add(new Aluno(rgm, nome, nascimento, cpf, email, endereco, municipio, uf, celular));
				// n ão acho que seja nescessário tbm informar a matricula, isso só deixaria as coisas piores para programar
			}
			return list;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}
	}
	
// Consultar aluno ----------------------------------------------------------------------------------------------------------------------------------------
 
	public Aluno consultaAluno(Aluno aluno) throws Exception {
		try {
			String SQL = "SELECT * FROM aluno WHERE rgm=?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, aluno.getRgm());
			rs = ps.executeQuery();
			Aluno a = new Aluno();
			while (rs.next()) {
				int rgm = rs.getInt("rgm");
				String nome = rs.getString("nome_aluno");
				String nascimento = rs.getString("data_nascimento");
				String cpf = rs.getString("cpf");
				String email = rs.getString("email");
				String endereco = rs.getString("endereco");
				String municipio = rs.getString("municipio");
				String uf = rs.getString("municipio");
				String celular = rs.getString("celular");
				a =new Aluno(rgm, nome, nascimento, cpf, email, endereco, municipio, uf, celular);
			}
			return a;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps, rs);
		}
	}
	
// Aletrar dados do Aluno ----------------------------------------------------------------------------------------------------------------------------------------
	
	public void alterarAluno(Aluno aluno) throws Exception {
		if (aluno == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			
			String SQLa = "UPDATE aluno SET nome_aluno=?, data_nascimento=?, cpf=?, email=?, endereco=?, municipio=?, uf=?, celular=? WHERE rgm=?";
			ps = conn.prepareStatement(SQLa);
			ps.setString(1, aluno.getNome());
			ps.setString(2, aluno.getDataNascimento());
			ps.setString(3, aluno.getCpf());
			ps.setString(4, aluno.getEmail());
			ps.setString(5, aluno.getEndereco());
			ps.setString(6, aluno.getMunicipio());
			ps.setString(7, aluno.getUf());
			ps.setString(8, aluno.getTelefone());
			ps.setInt(9, aluno.getRgm());
			ps.executeUpdate();
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
	
// Excluir dados do Aluno ----------------------------------------------------------------------------------------------------------------------------------------
	
	public void excluirAluno(Aluno aluno) throws Exception{
		
		if(aluno == null)
			throw new Exception("O valor passado nao pode ser nulo");
		try {
			
			String SQLb = "DELETE FROM boletim WHERE fk_aluno_rgm=?";
			ps = conn.prepareStatement(SQLb);
			ps.setInt(1, aluno.getRgm());
			ps.executeUpdate();
			String SQLm = "DELETE FROM matrícula WHERE fk_aluno_rgm=?";
			ps = conn.prepareStatement(SQLm);
			ps.setInt(1, aluno.getRgm());
			ps.executeUpdate();
			String SQLa = "DELETE FROM aluno WHERE rgm=?";
			ps = conn.prepareStatement(SQLa);
			ps.setInt(1, aluno.getRgm());
			ps.executeUpdate();
			
		} catch (SQLException sqle) {
			throw new Exception("Erro ao inserir dados " + sqle);
		} finally {
			ConnectionFactory.closeConnection(conn, ps);
		}
	}
	
// Consultar nome do aluno ----------------------------------------------------------------------------------------------------------------------------------------
 
	public Aluno consultaAluno(int rgm) throws Exception {
		try {
			String SQL = "SELECT * FROM aluno WHERE rgm=?";
			ps = conn.prepareStatement(SQL);
			ps.setInt(1, rgm);
			rs = ps.executeQuery();
			Aluno a = new Aluno();
			while (rs.next()) {
				String nome = rs.getString("nome_aluno");
				a =new Aluno(rgm, nome, "", "", "", "", "", "", "");
			}
			return a;
		} catch (SQLException sqle) {
			throw new Exception(sqle);
		} // não vou encerrar a conexão porque vou usar isso em um loop, tendo que chamar o método abaixo para fazer isso separadamente
	}
	
// fechar conexão ------------------------------------------------------------------------------------------------------------------------------------------------
	
	public void fecharConexao() throws Exception {
		ConnectionFactory.closeConnection(conn, ps, rs);
	}
}
