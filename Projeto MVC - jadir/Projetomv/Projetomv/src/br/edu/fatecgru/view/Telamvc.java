package br.edu.fatecgru.view;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.util.List;
import java.util.Vector;

import javax.swing.ButtonGroup;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFormattedTextField.AbstractFormatter;

//import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JSeparator;
import javax.swing.JTabbedPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.KeyStroke;
import javax.swing.text.MaskFormatter;

import br.edu.fatecgru.dao.AlunoDAO;
import br.edu.fatecgru.dao.BoletimDAO;
import br.edu.fatecgru.dao.CursoDAO;
import br.edu.fatecgru.dao.DisciplinaDAO;
import br.edu.fatecgru.dao.MatriculaDAO;
import br.edu.fatecgru.model.Aluno;
import br.edu.fatecgru.model.Boletim;
import br.edu.fatecgru.model.Curso;
import br.edu.fatecgru.model.Disciplina;
import br.edu.fatecgru.model.Matricula;

import javax.swing.JEditorPane;
import java.awt.Panel;
import java.awt.Color;
import javax.swing.DropMode;
import javax.swing.JTextPane;

public class Telamvc extends JFrame {

	
	private static final long serialVersionUID = 1L;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private JTextField edtRgm5;
	
	
//-------------------------------------------------------------------------------------------------------------------------------------------------------------
	AlunoDAO adao;	// já instanciando o alunoDAO (adao = 'a' de aluno + dao) para não precisar instanciar toda vez
	Aluno aluno;	// mesma coisa só que com o aluno
	MatriculaDAO mdao;
	Matricula matricula;
	Curso curso;
	CursoDAO cdao;
	Disciplina disciplina;
	DisciplinaDAO ddao;
	Boletim boletim;
	BoletimDAO bdao;
	
	CursoDAO cndao;
	CursoDAO cidao;
	Vector cursoNomes;
	Vector cursoIds;
	
	DisciplinaDAO dndao;
	DisciplinaDAO didao;
	Vector disciplinaNomes;
	Vector disciplinaIds;
	
	private JTextField edtCurso5;
	private JTextField edtDisciplina5;
//-------------------------------------------------------------------------------------------------------------------------------------------------------------

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Telamvc frame = new Telamvc();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
	

	/**
	 * Create the frame.
	 */
	public Telamvc() throws Exception {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 700, 475);
		
		
		
		// basicamente, eu estou criando um vetor com os nomes dos cursos para ser mostrado nos combobox
		cndao = new CursoDAO();
		cursoNomes = new Vector();
		cursoNomes = cndao.cursoVetorNomes();
		
		// aqui eu criei um vetor com os Ids dos curso, para que quando um curso seja selecionado, eu vou pegar o index dele no vetor de nome e passar para o vetor de Ids e pegar o Ids correspondente
		cidao = new CursoDAO();
		cursoIds = new Vector();
		cursoIds = cidao.cursoVetorIndex();
		
		// mesma coisa só que com as disciplinas
		dndao = new DisciplinaDAO();
		disciplinaNomes = new Vector();
		disciplinaNomes = dndao.disciplinaVetorNomes();

		disciplinaIds = new Vector();
		disciplinaIds = dndao.disciplinaVetorIndex();
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setBounds(24, 28, 652, 378);
		getContentPane().add(tabbedPane);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 230, 230));
		tabbedPane.addTab("Dados pessoais", null, panel, null);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("RGM......:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNewLabel.setBounds(10, 20, 105, 25);
		panel.add(lblNewLabel);
		
		JFormattedTextField edtRGM = new JFormattedTextField();
		edtRGM.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtRGM.setBounds(125, 20, 193, 28);
		panel.add(edtRGM);
		
		JLabel lblNome = new JLabel("Nome....:");
		lblNome.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNome.setBounds(10, 100, 105, 25);
		panel.add(lblNome);
		
		JFormattedTextField edtNome = new JFormattedTextField();
		edtNome.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtNome.setBounds(125, 100, 512, 28);
		panel.add(edtNome);
		
		JLabel lblDataDeNascimento = new JLabel("Nascimento:");
		lblDataDeNascimento.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblDataDeNascimento.setBounds(335, 60, 131, 25);
		panel.add(lblDataDeNascimento);
		
		JFormattedTextField edtDataNascimento = new JFormattedTextField(new MaskFormatter("##/##/####"));
		edtDataNascimento.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtDataNascimento.setBounds(478, 60, 159, 28);
		panel.add(edtDataNascimento);
		
		JLabel lblCpf = new JLabel("CPF.......:");
		lblCpf.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblCpf.setBounds(10, 60, 105, 25);
		panel.add(lblCpf);
		
		JFormattedTextField edtCPF = new JFormattedTextField(new MaskFormatter("###.###.###-##"));
		edtCPF.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtCPF.setBounds(125, 60, 193, 28);
		panel.add(edtCPF);
		
		JLabel lblEmail = new JLabel("Email.....:");
		lblEmail.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblEmail.setBounds(10, 140, 105, 25);
		panel.add(lblEmail);
		
		JFormattedTextField edtEmail = new JFormattedTextField();
		edtEmail.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtEmail.setBounds(125, 140, 512, 28);
		panel.add(edtEmail);
		
		JFormattedTextField edtEndereco = new JFormattedTextField();
		edtEndereco.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtEndereco.setBounds(125, 180, 512, 28);
		panel.add(edtEndereco);
		
		JLabel lblEnd = new JLabel("End........:");
		lblEnd.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblEnd.setBounds(10, 180, 105, 25);
		panel.add(lblEnd);
		
		JLabel lblDataDeNascimento_1 = new JLabel("Município:");
		lblDataDeNascimento_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblDataDeNascimento_1.setBounds(10, 220, 105, 25);
		panel.add(lblDataDeNascimento_1);
		
		JFormattedTextField edtMunicipio = new JFormattedTextField();
		edtMunicipio.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtMunicipio.setBounds(125, 220, 377, 28);
		panel.add(edtMunicipio);
		
		JLabel lblCpf_1 = new JLabel("UF:");
		lblCpf_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblCpf_1.setBounds(525, 220, 43, 25);
		panel.add(lblCpf_1);
		
		JLabel lblDataDeNascimento_1_1 = new JLabel("Celular...:");
		lblDataDeNascimento_1_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblDataDeNascimento_1_1.setBounds(335, 20, 105, 25);
		panel.add(lblDataDeNascimento_1_1);
		
		JFormattedTextField edtTelefone = new JFormattedTextField(new MaskFormatter("(##)#####-####"));
		edtTelefone.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtTelefone.setBounds(444, 20, 193, 28);
		panel.add(edtTelefone);
		
		JComboBox cmbUF = new JComboBox();
		cmbUF.setFont(new Font("Tahoma", Font.PLAIN, 16));
		cmbUF.setModel(new DefaultComboBoxModel(new String[] {"UF", "(AC)", "(AL)", "(AP)", "(AM)", "(BA)", "(CE)", "(DF)", "(ES)", "(GO)", "(MA)", "(MT)", "(MS)", "(MG)", "(PA)", "(PB)", "(PR)", "(PE)", "(PI)", "(RJ)", "(RN)", "(RS)", "(RO)", "(RR)", "(SC)", "(SP)", "(SE)", "(TO)"}));
		cmbUF.setBounds(570, 220, 67, 28);
		panel.add(cmbUF);
		
		JLabel lblDataDeNascimento_1_1_1 = new JLabel("Curso.....:");
		lblDataDeNascimento_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblDataDeNascimento_1_1_1.setBounds(10, 260, 105, 25);
		panel.add(lblDataDeNascimento_1_1_1);
		
		JComboBox cmbCurso = new JComboBox(cursoNomes);
		cmbCurso.setBounds(125, 260, 512, 28);
		panel.add(cmbCurso);
		
		JButton btnNovo1 = new JButton("Novo");
		btnNovo1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// limpar - aluno
				// limpa todo o texto dos campos e retorna os combo box's para o indice 0
				edtRGM.setText(null);
				edtTelefone.setText(null);
				edtCPF.setText(null);
				edtDataNascimento.setText(null);
				edtNome.setText(null);
				edtEmail.setText(null);
				edtEndereco.setText(null);
				edtMunicipio.setText(null);		// limpa o texto do campo edtMunicipio
				cmbCurso.setSelectedIndex(0);	// ainda não funciona pois nenhum curso foi cadastrado
				cmbUF.setSelectedIndex(0);		// retorna o combo box do curso para o otem de indice 0
			}
		});
		btnNovo1.setBounds(20, 305, 100, 35);
		panel.add(btnNovo1);
		
		JButton btnExcluir1 = new JButton("Excluir");
		btnExcluir1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// DELETAR - aluno
				// serve para deletar o aluno do banco de dados com base no rgm dele
				
				aluno = new Aluno();
				aluno.setRgm(Integer.parseInt(edtRGM.getText()));
				
				try {
					adao = new AlunoDAO();
					adao.excluirAluno(aluno);
					JOptionPane.showMessageDialog(null,"Aluno excluido com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				// sim, esse é o mesmo códugo do limpar aluno
				edtRGM.setText(null);
				edtTelefone.setText(null);
				edtCPF.setText(null);
				edtDataNascimento.setText(null);
				edtNome.setText(null);
				edtEmail.setText(null);
				edtEndereco.setText(null);
				edtMunicipio.setText(null);		// limpa o texto do campo edtMunicipio
				cmbCurso.setSelectedIndex(0);	
				cmbUF.setSelectedIndex(0);		// retorna o combo box do curso para o otem de indice 0
				
			}
		});
		btnExcluir1.setBounds(527, 305, 100, 35);
		panel.add(btnExcluir1);
		
		JButton btnSalvar1 = new JButton("Salvar");
		btnSalvar1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Salvar - aluno
				// Grava os dados do aluno no bd
				aluno = new Aluno();
				// populando o objeto aluno
				aluno.setRgm(Integer.parseInt(edtRGM.getText()));
				aluno.setTelefone(edtTelefone.getText());
				aluno.setCpf(edtCPF.getText());
				aluno.setDataNascimento(edtDataNascimento.getText());
				aluno.setNome(edtNome.getText());
				aluno.setEmail(edtEmail.getText());
				aluno.setEndereco(edtEndereco.getText());
				aluno.setMunicipio(edtMunicipio.getText());
				aluno.setUf((String) cmbUF.getSelectedItem());
				
				try {
					// chama alunoDAO >> abre o banco de dados
					adao = new AlunoDAO();
					adao.salvarAluno(aluno);
					JOptionPane.showMessageDialog(null,"Salvo com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				// Essa é a parte da matrícula
				int rgm = Integer.parseInt(edtRGM.getText());
				
				matricula = new Matricula();
				matricula.setIdMatricula( (int)Math.floor(3.1415*(rgm)+(5*rgm)));
				matricula.setfkAlunoRGM(rgm);
				int n = cmbCurso.getSelectedIndex();
				matricula.setfkIdCurso(Integer.parseInt((String) cursoIds.elementAt(n)));	// depois será preciso trocar para o cmbCurso, mas primeiro preciso definir os itens nele, e isso é um porre
				
				try {
					mdao = new MatriculaDAO();
					mdao.salvarMatricula(matricula);
					JOptionPane.showMessageDialog(null,"Salvo com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			} 
		});
		btnSalvar1.setBounds(140, 305, 100, 35);
		panel.add(btnSalvar1);
		
		JButton btnConsultar1 = new JButton("Consulta");
		btnConsultar1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//---------------------------------------------------------------------------------------------------------------------------------------------------------------
				//Consultar - Aluno
				aluno = new Aluno();
				aluno.setRgm(Integer.parseInt(edtRGM.getText()));
				try {
					adao = new AlunoDAO();
					aluno = adao.consultaAluno(aluno);
					edtTelefone.setText(aluno.getTelefone());
					edtCPF.setText(aluno.getCpf());
					edtDataNascimento.setText(aluno.getDataNascimento());
					edtNome.setText(aluno.getNome());
					edtEmail.setText(aluno.getEmail());
					edtEndereco.setText(aluno.getEndereco());
					edtMunicipio.setText(aluno.getMunicipio());
					cmbUF.setSelectedItem(aluno.getUf());
 
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
			}
		});
		btnConsultar1.setBounds(270, 305, 100, 35);
		panel.add(btnConsultar1);
		
		JButton btnAlterar1 = new JButton("Alterar");
		btnAlterar1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Alterar - Aluno
				// serve para alterar os dados do aluno no banco de dados, não altera o ID
				aluno = new Aluno();
				// populando o objeto aluno
				aluno.setRgm(Integer.parseInt(edtRGM.getText()));
				aluno.setTelefone(edtTelefone.getText());
				aluno.setCpf(edtCPF.getText());
				aluno.setDataNascimento(edtDataNascimento.getText());
				aluno.setNome(edtNome.getText());
				aluno.setEmail(edtEmail.getText());
				aluno.setEndereco(edtEndereco.getText());
				aluno.setMunicipio(edtMunicipio.getText());
				aluno.setUf((String) cmbUF.getSelectedItem());
				try {
					// chama alunoDAO >> abre o banco de dados
					adao = new AlunoDAO();
					adao.alterarAluno(aluno);
					JOptionPane.showMessageDialog(null,"Sobrescrito com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				// Essa é a parte da matrícula
				int rgm = Integer.parseInt(edtRGM.getText());
				
				try {
					mdao = new MatriculaDAO();
					
					matricula = new Matricula();
					matricula = mdao.consultaMatricula(rgm);
					int n = cmbCurso.getSelectedIndex();
					matricula.setfkIdCurso(Integer.parseInt((String) cursoIds.elementAt(n)));
					
					mdao.alterarMatricula(matricula);
					mdao.encerrarConexao();
					
					JOptionPane.showMessageDialog(null,"Matricula sobrescrita com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
			}
		});
		btnAlterar1.setBounds(400, 305, 100, 35);
		panel.add(btnAlterar1);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(230, 255, 231));
		tabbedPane.addTab("Curso", null, panel_1, null);
		panel_1.setLayout(null);
		
		JLabel lblCurso = new JLabel("Curso.....:");
		lblCurso.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblCurso.setBounds(10, 60, 105, 25);
		panel_1.add(lblCurso);
		
		JLabel lblCampus = new JLabel("Campus.:");
		lblCampus.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblCampus.setBounds(10, 100, 105, 25);
		panel_1.add(lblCampus);
		
		JLabel lblPerodo = new JLabel("Período..:");
		lblPerodo.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblPerodo.setBounds(10, 140, 105, 25);
		panel_1.add(lblPerodo);
		
		JRadioButton rdbtnMatutino2 = new JRadioButton("Matutino");
		buttonGroup.add(rdbtnMatutino2);
		rdbtnMatutino2.setBackground(new Color(230, 255, 231));
		rdbtnMatutino2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		rdbtnMatutino2.setBounds(125, 140, 105, 34);
		panel_1.add(rdbtnMatutino2);
		
		JRadioButton rdbtnVespertino2 = new JRadioButton("Vespertino");
		buttonGroup.add(rdbtnVespertino2);
		rdbtnVespertino2.setBackground(new Color(230, 255, 231));
		rdbtnVespertino2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		rdbtnVespertino2.setBounds(304, 140, 122, 34);
		panel_1.add(rdbtnVespertino2);
		
		JRadioButton rdbtnNoturno2 = new JRadioButton("Noturno");
		buttonGroup.add(rdbtnNoturno2);
		rdbtnNoturno2.setBackground(new Color(230, 255, 231));
		rdbtnNoturno2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		rdbtnNoturno2.setBounds(515, 140, 122, 34);
		panel_1.add(rdbtnNoturno2);
		
		JFormattedTextField edtNome2 = new JFormattedTextField();
		edtNome2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtNome2.setBounds(125, 60, 512, 28);
		panel_1.add(edtNome2);
		
		JFormattedTextField edtCampus2 = new JFormattedTextField();
		edtCampus2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtCampus2.setBounds(125, 100, 512, 28);
		panel_1.add(edtCampus2);
		
		JLabel lblNomeCurso = new JLabel("ID..........:");
		lblNomeCurso.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNomeCurso.setBounds(10, 20, 105, 25);
		panel_1.add(lblNomeCurso);
		
		JFormattedTextField edtId2 = new JFormattedTextField();
		edtId2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtId2.setBounds(125, 20, 512, 28);
		panel_1.add(edtId2);
		

		JTextArea txtListar2 = new JTextArea();
		txtListar2.setRows(4);
		txtListar2.setTabSize(1);
		txtListar2.setColumns(1);
		txtListar2.setBounds(10, 180, 627, 83);
		panel_1.add(txtListar2);
		
		JButton btnNovo2 = new JButton("Novo");
		btnNovo2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// novo na aba curso
				edtId2.setText(null);
				edtNome2.setText(null);
				edtCampus2.setText(null);
				rdbtnMatutino2.setSelected(false);
				rdbtnVespertino2.setSelected(false);
				rdbtnNoturno2.setSelected(false);
				txtListar2.setText(null);
				
			}
		});
		
		btnNovo2.setBounds(10, 290, 100, 35);
		panel_1.add(btnNovo2);
		
		JButton btnSalvar2 = new JButton("Salvar");
		btnSalvar2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Salvar - curso
				// Grava os dados do curso no bd
				curso = new Curso();
				
				// populando o objeto curso
				curso.setIdCurso(Integer.parseInt(edtId2.getText()));
				curso.setNomeCurso(edtNome2.getText());
				curso.setCampus(edtCampus2.getText());
				
				//para saber qual foi a opção marcada
				if (rdbtnMatutino2.isSelected()) {
					curso.setPeriodo("Matutino");
				} else if (rdbtnVespertino2.isSelected()) {
					curso.setPeriodo("Vespertino");
				} else if (rdbtnNoturno2.isSelected()) {
					curso.setPeriodo("Noturno");
				} else {
					curso.setPeriodo("Matutino");
				}
				
				try {
					// chama cursoDAO >> abre o banco de dados
					cdao = new CursoDAO();
					cdao.salvarCurso(curso);
					JOptionPane.showMessageDialog(null,"Salvo com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
			}
		});
		btnSalvar2.setBounds(115, 290, 100, 35);
		panel_1.add(btnSalvar2);
		
		JButton btnConsultar2 = new JButton("Consulta");
		btnConsultar2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Consultar - curso
				// procura os dados do curso no bd
				curso = new Curso();
				curso.setIdCurso(Integer.parseInt(edtId2.getText()));
				try {
					cdao = new CursoDAO();
					curso = cdao.consultaCurso(curso);
					edtNome2.setText(curso.getNomeCurso());
					edtCampus2.setText(curso.getCampus());
					if(curso.getPeriodo() == "Matutino") {
						rdbtnMatutino2.setSelected(true);
						rdbtnVespertino2.setSelected(false);
						rdbtnNoturno2.setSelected(false);
					} else if(curso.getPeriodo() == "Vespertino") {
						rdbtnMatutino2.setSelected(false);
						rdbtnVespertino2.setSelected(true);
						rdbtnNoturno2.setSelected(false);
					} else if(curso.getPeriodo() == "Noturno") {
						rdbtnMatutino2.setSelected(false);
						rdbtnVespertino2.setSelected(false);
						rdbtnNoturno2.setSelected(true);
					}
 
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
			}
		});
		btnConsultar2.setBounds(221, 290, 100, 35);
		panel_1.add(btnConsultar2);
		
		JButton btnAlterar2 = new JButton("Alterar");
		btnAlterar2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Alterar - Curso
				// serve para alterar os dados do curso no banco de dados, não altera o ID
				curso = new Curso();
				// populando o objeto curso
				curso.setIdCurso(Integer.parseInt(edtId2.getText()));
				curso.setNomeCurso(edtNome2.getText());
				curso.setCampus(edtCampus2.getText());
				if (rdbtnMatutino2.isSelected()) {
					curso.setPeriodo("Matutino");
				} else if (rdbtnVespertino2.isSelected()) {
					curso.setPeriodo("Vespertino");
				} else if (rdbtnNoturno2.isSelected())
					curso.setPeriodo("Noturno");
				try {
					// chama CursoDAO >> abre o banco de dados
					cdao = new CursoDAO();
					cdao.alterarCurso(curso);
					JOptionPane.showMessageDialog(null,"Sobrescrito com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
			}
		});
		btnAlterar2.setBounds(432, 290, 100, 35);
		panel_1.add(btnAlterar2);
		
		JButton btnExcluir2 = new JButton("Excluir");
		btnExcluir2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// DELETAR - aluno
				// serve para deletar o aluno do banco de dados com base no rgm dele
				
				curso = new Curso();
				curso.setIdCurso(Integer.parseInt(edtId2.getText()));
				
				try {
					cdao = new CursoDAO();
					cdao.excluirCurso(curso);
					JOptionPane.showMessageDialog(null,"Curso excluido com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				// novo na aba curso
				edtId2.setText(null);
				edtNome2.setText(null);
				edtCampus2.setText(null);
				rdbtnMatutino2.setSelected(false);
				rdbtnVespertino2.setSelected(false);
				rdbtnNoturno2.setSelected(false);
				txtListar2.setText(null);
				
				
			}
		});
		btnExcluir2.setBounds(537, 290, 100, 35);
		panel_1.add(btnExcluir2);
		
		JButton btnListar2 = new JButton("Listar");
		btnListar2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//--------------------------------------------------------------------------------------------------------------------------------------------------*
				// Listar - curso
				// chamar CursoDAO
				try {
					cdao = new CursoDAO();
					List <Curso> curso = cdao.todosCursos();
					// popular a tela
					for(Curso a: curso) {
						txtListar2.append("\nId.......:\t"+a.getIdCurso()+
										  "\nNome.....:\t"+a.getNomeCurso()+
						  				  "\nCAmpus...:\t"+a.getCampus()+
						  				  "\nPeriodo..:\t"+a.getPeriodo()+
						  				  "\n");
					}
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
				
			}
		});
		btnListar2.setBounds(327, 290, 100, 35);
		panel_1.add(btnListar2);
		
		Panel panel_4 = new Panel();
		panel_4.setBackground(new Color(230, 248, 255));
		tabbedPane.addTab("Disciplina", null, panel_4, null);
		panel_4.setLayout(null);
		
		JLabel lblNomeCurso_1 = new JLabel("ID..........:");
		lblNomeCurso_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNomeCurso_1.setBounds(10, 20, 105, 25);
		panel_4.add(lblNomeCurso_1);
		
		JLabel lblCurso_1 = new JLabel("Nome....:");
		lblCurso_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblCurso_1.setBounds(10, 60, 105, 25);
		panel_4.add(lblCurso_1);
		
		JLabel lblCampus_1 = new JLabel("Curso.....:");
		lblCampus_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblCampus_1.setBounds(10, 100, 105, 25);
		panel_4.add(lblCampus_1);
		
		JComboBox cmbCurso3 = new JComboBox(cursoNomes);
		cmbCurso3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		cmbCurso3.setBounds(125, 100, 512, 28);
		panel_4.add(cmbCurso3);
		
		JFormattedTextField edtNome3 = new JFormattedTextField();
		edtNome3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtNome3.setBounds(125, 60, 512, 28);
		panel_4.add(edtNome3);
		
		JFormattedTextField edtId3 = new JFormattedTextField();
		edtId3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtId3.setBounds(125, 20, 512, 28);
		panel_4.add(edtId3);

		JTextArea txtListar3 = new JTextArea();
		txtListar3.setTabSize(1);
		txtListar3.setRows(4);
		txtListar3.setColumns(1);
		txtListar3.setBounds(10, 150, 627, 120);
		panel_4.add(txtListar3);
		
		JButton btnNovo3 = new JButton("Novo");
		btnNovo3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//---------------------------------------------------------------------------------------------------------------------------------------------------*
				// Novo - Disciplina
				edtId3.setText(null);
				edtNome3.setText(null);
				cmbCurso3.setSelectedIndex(0);
				txtListar3.setText(null);
				
				
			}
		});
		btnNovo3.setBounds(10, 290, 100, 35);
		panel_4.add(btnNovo3);
		
		JButton btnSalvar3 = new JButton("Salvar");
		btnSalvar3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// Salvar - Disciplina
				disciplina = new Disciplina();
				disciplina.setIdDisciplina(Integer.parseInt(edtId3.getText()));
				disciplina.setNomeDisciplina(edtNome3.getText());
				int n = cmbCurso.getSelectedIndex();
				disciplina.setfk_curso_idCurso(Integer.parseInt((String) cursoIds.elementAt(n)));
				try {
					ddao = new DisciplinaDAO();
					ddao.salvarDisciplina(disciplina);
					JOptionPane.showMessageDialog(null,"Disciplina salva com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			
				
				
			}
		});
		btnSalvar3.setBounds(115, 290, 100, 35);
		panel_4.add(btnSalvar3);
		
		JButton btnConsultar3 = new JButton("Consulta");
		btnConsultar3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// consultar - Disciplina
				disciplina = new Disciplina();
				disciplina.setIdDisciplina(Integer.parseInt(edtId3.getText()));
				
				try {
					cdao = new CursoDAO();
					ddao = new DisciplinaDAO();
					disciplina = ddao.consultaDisciplina(disciplina);
					edtNome3.setText(disciplina.getNomeDisciplina());
					cmbCurso3.setSelectedItem(cdao.consultaCurso(disciplina.getfk_curso_idCurso()));
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
				
			}
		});
		btnConsultar3.setBounds(221, 290, 100, 35);
		panel_4.add(btnConsultar3);
		
		JButton btnListar3 = new JButton("Listar");
		btnListar3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// listar - Disciplina
				try {
					ddao = new DisciplinaDAO();
					List <Disciplina> disciplina = ddao.todasDisciplinas();
					// popular a tela
					for(Disciplina a: disciplina) {
						txtListar3.append("\nId.......:\t"+a.getIdDisciplina()+
										  "\nNome.....:\t"+a.getNomeDisciplina()+
						  				  "\nCurso....:\t"+a.getfk_curso_idCurso()+
						  				  "\n");
					}
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
			}
		});
		btnListar3.setBounds(327, 290, 100, 35);
		panel_4.add(btnListar3);
		
		JButton btnAlterar3 = new JButton("Alterar");
		btnAlterar3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				//p
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// alterar - Disciplina
				disciplina = new Disciplina();
				disciplina.setIdDisciplina(Integer.parseInt(edtId3.getText()));
				disciplina.setNomeDisciplina(edtNome3.getText());
				//int n = cmbCurso.getSelectedIndex();
				disciplina.setfk_curso_idCurso(Integer.parseInt((String) cursoIds.elementAt(cmbCurso.getSelectedIndex())));
				try {
					ddao = new DisciplinaDAO();
					ddao.alterarDisciplina(disciplina);
					JOptionPane.showMessageDialog(null,("Disciplina sobrescrita com sucesso"));
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
			}
		});
		btnAlterar3.setBounds(432, 290, 100, 35);
		panel_4.add(btnAlterar3);
		
		JButton btnExcluir3 = new JButton("Excluir");
		btnExcluir3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// excluir - Disciplina
				disciplina = new Disciplina();
				disciplina.setIdDisciplina(Integer.parseInt(edtId3.getText()));
				try {
					ddao = new DisciplinaDAO();
					ddao.excluirDisciplina(disciplina);
					JOptionPane.showMessageDialog(null,("Disciplina excluida com sucesso"));
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
			}
		});
		btnExcluir3.setBounds(537, 290, 100, 35);
		panel_4.add(btnExcluir3);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(new Color(255, 247, 230));
		tabbedPane.addTab("Notas e Faltas", null, panel_2, null);
		panel_2.setLayout(null);
		
		JFormattedTextField edtNota4 = new JFormattedTextField();
		edtNota4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtNota4.setBounds(125, 100, 56, 28);
		panel_2.add(edtNota4);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Semestre:");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNewLabel_1_1_1.setBounds(417, 100, 110, 25);
		panel_2.add(lblNewLabel_1_1_1);
		
		JComboBox cmbSemestre4 = new JComboBox();
		cmbSemestre4.setModel(new DefaultComboBoxModel(new String[] {"NF", "2020 - 1", "2020 - 2", "2021 - 1", "2021 - 2", "2022 - 1", "2022 - 2", "2023 - 1", "2023 - 2", "2024 - 1", "2024 - 2", "2025 - 1", "2025 - 2"}));
		cmbSemestre4.setFont(new Font("Tahoma", Font.PLAIN, 16));
		cmbSemestre4.setBounds(532, 100, 105, 28);
		panel_2.add(cmbSemestre4);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Nota.......:");
		lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNewLabel_1_1_1_1.setBounds(10, 100, 110, 25);
		panel_2.add(lblNewLabel_1_1_1_1);
		
		JLabel lblNewLabel_1_1_1_2 = new JLabel("Faltas.....:");
		lblNewLabel_1_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNewLabel_1_1_1_2.setBounds(214, 100, 110, 25);
		panel_2.add(lblNewLabel_1_1_1_2);
		
		JFormattedTextField edtFalta4 = new JFormattedTextField();
		edtFalta4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtFalta4.setBounds(329, 100, 56, 28);
		panel_2.add(edtFalta4);
		
		JLabel lblNomeCurso_1_1 = new JLabel("RGM......:");
		lblNomeCurso_1_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNomeCurso_1_1.setBounds(10, 20, 105, 25);
		panel_2.add(lblNomeCurso_1_1);
		
		JLabel lblCurso_1_1 = new JLabel("Disciplina:");
		lblCurso_1_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblCurso_1_1.setBounds(10, 60, 105, 25);
		panel_2.add(lblCurso_1_1);
		
		JFormattedTextField edtDisciplina4 = new JFormattedTextField();
		edtDisciplina4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtDisciplina4.setBounds(125, 60, 512, 28);
		panel_2.add(edtDisciplina4);
		
		JFormattedTextField edtRgm4 = new JFormattedTextField();
		edtRgm4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		edtRgm4.setBounds(125, 20, 512, 28);
		panel_2.add(edtRgm4);
		
		JTextArea txtListar4 = new JTextArea();
		txtListar4.setTabSize(1);
		txtListar4.setRows(4);
		txtListar4.setColumns(1);
		txtListar4.setBounds(10, 150, 627, 120);
		panel_2.add(txtListar4);
		
		JButton btnNovo4 = new JButton("Novo");
		btnNovo4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// novo - notas e faltas
				edtRgm4.setText(null);
				edtDisciplina4.setText(null);
				edtNota4.setText(null);
				edtFalta4.setText(null);
				cmbSemestre4.setSelectedIndex(0);
				txtListar4.setText(null);

				
				
			}
		});
		btnNovo4.setBounds(10, 290, 100, 35);
		panel_2.add(btnNovo4);
		
		JButton btnSalvar4 = new JButton("Salvar");
		btnSalvar4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// salvar - notas e faltas
				boletim = new Boletim();
				boletim.setSemestre((String) cmbSemestre4.getSelectedItem());
				boletim.setFaltas(Integer.parseInt(edtFalta4.getText()));
				boletim.setNota(Float.parseFloat(edtNota4.getText()));
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					bdao.salvarBoletim(boletim);
					JOptionPane.showMessageDialog(null,"Boletim salvo com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
				
			}
		});
		btnSalvar4.setBounds(115, 290, 100, 35);
		panel_2.add(btnSalvar4);
		
		JButton btnConsultar4 = new JButton("Consulta");
		btnConsultar4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// Consultar - notas e faltas
				boletim = new Boletim();
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					boletim = bdao.consultaBoletim(boletim);
					edtRgm4.setText(String.valueOf(boletim.getfkAlunoRGM()));
					edtDisciplina4.setText(String.valueOf(boletim.getfkIdDisciplina()));
					edtNota4.setText(String.valueOf(boletim.getNota()));
					edtFalta4.setText(String.valueOf(boletim.getFaltas()));
					cmbSemestre4.setToolTipText(boletim.getSemestre());
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
			}
		});
		btnConsultar4.setBounds(221, 290, 100, 35);
		panel_2.add(btnConsultar4);
		
		JButton btnListar4 = new JButton("Listar");
		btnListar4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// listar - notas e faltas

				aluno = new Aluno();
				disciplina = new Disciplina();
				
				try {
					adao = new AlunoDAO();
					ddao = new DisciplinaDAO();
					bdao = new BoletimDAO();
					List <Boletim> boletim = bdao.todosBoletins();
					// popular a tela
					for(Boletim a: boletim) {
						aluno = adao.consultaAluno(a.getfkAlunoRGM());
						disciplina = ddao.consultaDisciplina(a.getfkIdDisciplina());
						txtListar4.append("\nRGM.......:\t"+a.getfkAlunoRGM()+
										  "\nAluno.....:\t"+aluno.getNome()+
						  				  "\nMatéria...:\t"+disciplina.getNomeDisciplina()+
						  				  "\nSemestre..:\t"+a.getSemestre()+
						  				  "\nNota......:\t"+String.valueOf(a.getNota())+
						  				  "\nFalats....:\t"+String.valueOf(a.getFaltas())+
						  				  "\n");
					}
					adao.fecharConexao();	// como os consultar nome de ambos acima estam em um loop, eu precisei encerrar a conexão de uma outra aneira, à parte com um método feito para isso
					ddao.fecharConexao();
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				
			}
		});
		btnListar4.setBounds(327, 290, 100, 35);
		panel_2.add(btnListar4);
		
		JButton btnAlterar4 = new JButton("Alterar");
		btnAlterar4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//  ----------------------------------------------------------------------------------------------------------------------------------------------------------
				// Alterar - notas e faltas
				boletim.setSemestre((String) cmbSemestre4.getSelectedItem());
				boletim.setFaltas(Integer.parseInt(edtFalta4.getText()));
				boletim.setNota(Float.parseFloat(edtNota4.getText()));
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					bdao.alterarBoletim(boletim);
					JOptionPane.showMessageDialog(null, "Boletim sobrescrito com sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1);
				}
				
				
			}
		});
		btnAlterar4.setBounds(432, 290, 100, 35);
		panel_2.add(btnAlterar4);
		
		JButton btnExcluir4 = new JButton("Excluir");
		btnExcluir4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//------------------------------------------------------------------------------------------------------------------------------------------------------------------------
				// excluir - notas e faltas
				boletim = new Boletim();
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					bdao.excluirBoletim(boletim);
					JOptionPane.showMessageDialog(null, "Boletim excluido com sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1);
				}
				
				
			}
		});
		btnExcluir4.setBounds(537, 290, 100, 35);
		panel_2.add(btnExcluir4);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBackground(new Color(237, 230, 255));
		tabbedPane.addTab("Boletim", null, panel_3, null);
		panel_3.setLayout(null);
		
		JLabel lblNewLabel_2 = new JLabel("RGM........:");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNewLabel_2.setBounds(10, 40, 115, 25);
		panel_3.add(lblNewLabel_2);
		
		JLabel lblNome_1 = new JLabel("Semestre.:");
		lblNome_1.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNome_1.setBounds(10, 120, 115, 25);
		panel_3.add(lblNome_1);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Curso.......:");
		lblNewLabel_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNewLabel_1_1_2.setBounds(10, 80, 120, 25);
		panel_3.add(lblNewLabel_1_1_2);
		
		JLabel lblNewLabel_1_1_3 = new JLabel("Disciplina.:");
		lblNewLabel_1_1_3.setFont(new Font("Tahoma", Font.PLAIN, 24));
		lblNewLabel_1_1_3.setBounds(10, 160, 115, 25);
		panel_3.add(lblNewLabel_1_1_3);
		
		edtRgm5 = new JTextField();
		edtRgm5.setBounds(140, 40, 200, 28);
		panel_3.add(edtRgm5);
		edtRgm5.setColumns(10);
		
		JComboBox cmbSemestre5 = new JComboBox();
		cmbSemestre5.setModel(new DefaultComboBoxModel(new String[] {"NF", "2020 - 1", "2020 - 2", "2021 - 1", "2021 - 2", "2022 - 1", "2022 - 2", "2023 - 1", "2023 - 2", "2024 - 1", "2024 - 2", "2025 - 1", "2025 - 2"}));
		cmbSemestre5.setBounds(140, 120, 200, 28);
		panel_3.add(cmbSemestre5);

		JTextArea txtListar5 = new JTextArea();
		txtListar5.setBounds(367, 33, 248, 285);
		panel_3.add(txtListar5);
		
		JButton btnPesquisar5 = new JButton("Pesquisar");
		btnPesquisar5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//---------------------------------------------------------------------------------------------------------------------------------------------
				// pesquisar - Boletim
				
				
				//boletim = new Boletim();
				//boletim.setfkAlunoRGM(Integer.parseInt(edtRgm5.getText()));
				
				
				
				/*int iddisciplina;
				String semestre;
				
				if (edtDisciplina5.getText() == "")
					iddisciplina = 0;
				else
					iddisciplina = Integer.parseInt(edtDisciplina5.getText());
				
				if (cmbSemestre5.getSelectedIndex() == 0)
					semestre = null;
				else
					semestre = String.valueOf(cmbSemestre5.getSelectedItem());*/
				
				try {

					int rgm = Integer.parseInt(edtRgm5.getText());
					
					adao = new AlunoDAO();
					ddao = new DisciplinaDAO();
					bdao = new BoletimDAO();
					//cdao = new CursoDAO();
					//mdao = new MatriculaDAO();
					
					//curso = new Curso();
					aluno = new Aluno();
					//matricula = new Matricula();
					
					//curso = cdao.consultaCurso(matricula.getfkIdCurso());
					disciplina = new Disciplina();
					aluno = adao.consultaAluno(rgm);
					
					List <Boletim> boletim = bdao.pesquisarBoletins(rgm, 0, null);

					txtListar5.append("\nRGM.......:\t"+aluno.getRgm()+
									  "\nAluno.....:\t"+aluno.getNome()+"\n");
					// popular a tela
					for(Boletim a: boletim) {
						aluno = adao.consultaAluno(a.getfkAlunoRGM());
						disciplina = ddao.consultaDisciplina(a.getfkIdDisciplina());
						txtListar5.append("\nDisciplina:\t"+disciplina.getNomeDisciplina()+
						  				  "\nSemestre..:\t"+a.getSemestre()+
						  				  "\nNota......:\t"+String.valueOf(a.getNota())+
						  				  "\nFalats....:\t"+String.valueOf(a.getFaltas())+
						  				  "\n");
					}
					adao.fecharConexao();	// como os consultar nome de ambos acima estam em um loop, eu precisei encerrar a conexão de uma outra aneira, à parte com um método feito para isso
					ddao.fecharConexao();
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1);
				}
				
				
			}
		});
		btnPesquisar5.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnPesquisar5.setBounds(202, 220, 105, 35);
		panel_3.add(btnPesquisar5);
		
		JButton btnNovo5 = new JButton("Novo");
		btnNovo5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
					//------------------------------------------------------------------------------------------------------------------------------------------------------------------------
				// novo - Boletim
				edtRgm5.setText(null);
				edtCurso5.setText(null);
				cmbSemestre5.setSelectedIndex(0);
				edtDisciplina5.setText(null);
				txtListar5.setText(null);
				
				
			}
		});
		btnNovo5.setFont(new Font("Tahoma", Font.PLAIN, 14));
		btnNovo5.setBounds(40, 220, 105, 35);
		panel_3.add(btnNovo5);
		
		edtCurso5 = new JTextField();
		edtCurso5.setColumns(10);
		edtCurso5.setBounds(140, 80, 200, 28);
		panel_3.add(edtCurso5);
		
		edtDisciplina5 = new JTextField();
		edtDisciplina5.setColumns(10);
		edtDisciplina5.setBounds(140, 160, 200, 28);
		panel_3.add(edtDisciplina5);
		
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		
//************************************************************************************************************************************
		JMenu mnNewMenu = new JMenu("Aluno");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Salvar");
		mntmNewMenuItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK));
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Salvar - aluno
				// Grava os dados do aluno no bd
				aluno = new Aluno();
				// populando o objeto aluno
				aluno.setRgm(Integer.parseInt(edtRGM.getText()));
				aluno.setTelefone(edtTelefone.getText());
				aluno.setCpf(edtCPF.getText());
				aluno.setDataNascimento(edtDataNascimento.getText());
				aluno.setNome(edtNome.getText());
				aluno.setEmail(edtEmail.getText());
				aluno.setEndereco(edtEndereco.getText());
				aluno.setMunicipio(edtMunicipio.getText());
				aluno.setUf((String) cmbUF.getSelectedItem());
			
				try {
					// chama alunoDAO >> abre o banco de dados
					adao = new AlunoDAO();
					adao.salvarAluno(aluno);
					JOptionPane.showMessageDialog(null,"Salvo com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				// Essa é a parte da matrícula
				int rgm = Integer.parseInt(edtRGM.getText());
			
				matricula = new Matricula();
				matricula.setIdMatricula( (int)Math.floor(3.1415*(rgm)+(5*rgm)));
				matricula.setfkAlunoRGM(rgm);
				int n = cmbCurso.getSelectedIndex();
				matricula.setfkIdCurso(Integer.parseInt((String) cursoIds.elementAt(n)));	// depois será preciso trocar para o cmbCurso, mas primeiro preciso definir os itens nele, e isso é um porre
				
				try {
					mdao = new MatriculaDAO();
					mdao.salvarMatricula(matricula);
					JOptionPane.showMessageDialog(null,"Salvo com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			
			}
		});
		mnNewMenu.add(mntmNewMenuItem);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Alterar");
		mntmNewMenuItem_1.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK));
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Alterar - Aluno
				// serve para alterar os dados do aluno no banco de dados, não altera o ID
				aluno = new Aluno();
				// populando o objeto aluno
				aluno.setRgm(Integer.parseInt(edtRGM.getText()));
				aluno.setTelefone(edtTelefone.getText());
				aluno.setCpf(edtCPF.getText());
				aluno.setDataNascimento(edtDataNascimento.getText());
				aluno.setNome(edtNome.getText());
				aluno.setEmail(edtEmail.getText());
				aluno.setEndereco(edtEndereco.getText());
				aluno.setMunicipio(edtMunicipio.getText());
				aluno.setUf((String) cmbUF.getSelectedItem());
				try {
					// chama alunoDAO >> abre o banco de dados
					adao = new AlunoDAO();
					adao.alterarAluno(aluno);
					JOptionPane.showMessageDialog(null,"Sobrescrito com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				// Essa é a parte da matrícula
				int rgm = Integer.parseInt(edtRGM.getText());
				
				try {
					mdao = new MatriculaDAO();
					
					matricula = new Matricula();
					matricula = mdao.consultaMatricula(rgm);
					int n = cmbCurso.getSelectedIndex();
					matricula.setfkIdCurso(Integer.parseInt((String) cursoIds.elementAt(n)));
					
					mdao.alterarMatricula(matricula);
					mdao.encerrarConexao();
					
					JOptionPane.showMessageDialog(null,"Matricula sobrescrita com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
			}
		});
		mnNewMenu.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Consultar");
		mntmNewMenuItem_2.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK));
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					//---------------------------------------------------------------------------------------------------------------------------------------------------------------
				//Consultar - Aluno
				aluno = new Aluno();
				aluno.setRgm(Integer.parseInt(edtRGM.getText()));
				try {
					adao = new AlunoDAO();
					aluno = adao.consultaAluno(aluno);
					edtTelefone.setText(aluno.getTelefone());
					edtCPF.setText(aluno.getCpf());
					edtDataNascimento.setText(aluno.getDataNascimento());
					edtNome.setText(aluno.getNome());
					edtEmail.setText(aluno.getEmail());
					edtEndereco.setText(aluno.getEndereco());
					edtMunicipio.setText(aluno.getMunicipio());
					cmbUF.setSelectedItem(aluno.getUf());
 
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			}
		});
		mnNewMenu.add(mntmNewMenuItem_2);
		
		JMenuItem mntmNewMenuItem_3 = new JMenuItem("Excluir");
		mntmNewMenuItem_3.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, InputEvent.CTRL_DOWN_MASK));
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// DELETAR - aluno
				// serve para deletar o aluno do banco de dados com base no rgm dele
				
				aluno = new Aluno();
				aluno.setRgm(Integer.parseInt(edtRGM.getText()));
				
				try {
					adao = new AlunoDAO();
					adao.excluirAluno(aluno);
					JOptionPane.showMessageDialog(null,"Aluno excluido com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				
				// sim, esse é o mesmo códugo do limpar aluno
				edtRGM.setText(null);
				edtTelefone.setText(null);
				edtCPF.setText(null);
				edtDataNascimento.setText(null);
				edtNome.setText(null);
				edtEmail.setText(null);
				edtEndereco.setText(null);
				edtMunicipio.setText(null);		// limpa o texto do campo edtMunicipio
				cmbCurso.setSelectedIndex(0);	
				cmbUF.setSelectedIndex(0);		// retorna o combo box do curso para o otem de indice 0
				}
			});
		mnNewMenu.add(mntmNewMenuItem_3);
		
		JSeparator separator = new JSeparator();
		mnNewMenu.add(separator);
		
		JMenuItem mntmNewMenuItem_4 = new JMenuItem("Sair");
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				System.exit(0);
			}
		});
		mntmNewMenuItem_4.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_R, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
		mnNewMenu.add(mntmNewMenuItem_4);
		
//************************************************************************************************************************************		

		JMenu mnNewMenu2 = new JMenu("Curso");
		menuBar.add(mnNewMenu2);
		
		JMenuItem mntmNewMenuItem21 = new JMenuItem("Salvar");
		mntmNewMenuItem21.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem21.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Salvar - curso
				// Grava os dados do curso no bd
				curso = new Curso();
				
				// populando o objeto curso
				curso.setIdCurso(Integer.parseInt(edtId2.getText()));
				curso.setNomeCurso(edtNome2.getText());
				curso.setCampus(edtCampus2.getText());
				
				//para saber qual foi a opção marcada
				if (rdbtnMatutino2.isSelected()) {
					curso.setPeriodo("Matutino");
				} else if (rdbtnVespertino2.isSelected()) {
					curso.setPeriodo("Vespertino");
				} else if (rdbtnNoturno2.isSelected()) {
					curso.setPeriodo("Noturno");
				} else {
					curso.setPeriodo("Matutino");
				}
				
				try {
					// chama cursoDAO >> abre o banco de dados
					cdao = new CursoDAO();
					cdao.salvarCurso(curso);
					JOptionPane.showMessageDialog(null,"Salvo com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			
			}
		});
		mnNewMenu2.add(mntmNewMenuItem21);
		
		
		
		JMenuItem mntmNewMenuItem22 = new JMenuItem("Consultar");
		mntmNewMenuItem22.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem22.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Consultar - curso
				// procura os dados do curso no bd
				curso = new Curso();
				curso.setIdCurso(Integer.parseInt(edtId2.getText()));
				try {
					cdao = new CursoDAO();
					curso = cdao.consultaCurso(curso);
					edtNome2.setText(curso.getNomeCurso());
					edtCampus2.setText(curso.getCampus());
					if(curso.getPeriodo() == "Matutino") {
						rdbtnMatutino2.setSelected(true);
						rdbtnVespertino2.setSelected(false);
						rdbtnNoturno2.setSelected(false);
					} else if(curso.getPeriodo() == "Vespertino") {
						rdbtnMatutino2.setSelected(false);
						rdbtnVespertino2.setSelected(true);
						rdbtnNoturno2.setSelected(false);
					} else if(curso.getPeriodo() == "Noturno") {
						rdbtnMatutino2.setSelected(false);
						rdbtnVespertino2.setSelected(false);
						rdbtnNoturno2.setSelected(true);
					}
 
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			
			}
		});
		mnNewMenu2.add(mntmNewMenuItem22);
		
		
		
		JMenuItem mntmNewMenuItem23 = new JMenuItem("Alterar");
		mntmNewMenuItem23.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem23.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// Alterar - Curso
				// serve para alterar os dados do curso no banco de dados, não altera o ID
				curso = new Curso();
				// populando o objeto curso
				curso.setIdCurso(Integer.parseInt(edtId2.getText()));
				curso.setNomeCurso(edtNome2.getText());
				curso.setCampus(edtCampus2.getText());
				if (rdbtnMatutino2.isSelected()) {
					curso.setPeriodo("Matutino");
				} else if (rdbtnVespertino2.isSelected()) {
					curso.setPeriodo("Vespertino");
				} else if (rdbtnNoturno2.isSelected())
					curso.setPeriodo("Noturno");
				try {
					// chama CursoDAO >> abre o banco de dados
					cdao = new CursoDAO();
					cdao.alterarCurso(curso);
					JOptionPane.showMessageDialog(null,"Sobrescrito com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			
			}
		});
		mnNewMenu2.add(mntmNewMenuItem23);
		
		
		
		JMenuItem mntmNewMenuItem24 = new JMenuItem("Deletar");
		mntmNewMenuItem24.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem24.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//-------------------------------------------------------------------------------------------------------------------------------------------------------------
				// DELETAR - aluno
				// serve para deletar o aluno do banco de dados com base no rgm dele
				
				curso = new Curso();
				curso.setIdCurso(Integer.parseInt(edtId2.getText()));
				
				try {
					cdao = new CursoDAO();
					cdao.excluirCurso(curso);
					JOptionPane.showMessageDialog(null,"Curso excluido com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
				// novo na aba curso
				edtId2.setText(null);
				edtNome2.setText(null);
				edtCampus2.setText(null);
				rdbtnMatutino2.setSelected(false);
				rdbtnVespertino2.setSelected(false);
				rdbtnNoturno2.setSelected(false);
				txtListar2.setText(null);
			
			}
		});
		mnNewMenu2.add(mntmNewMenuItem24);
		
		
		JMenuItem mntmNewMenuItem25 = new JMenuItem("Listar");
		mntmNewMenuItem25.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem25.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
					//--------------------------------------------------------------------------------------------------------------------------------------------------*
				// Listar - curso
				// chamar CursoDAO
				try {
					cdao = new CursoDAO();
					List <Curso> curso = cdao.todosCursos();
					// popular a tela
					for(Curso a: curso) {
						txtListar2.append("\nId.......:\t"+a.getIdCurso()+
										  "\nNome.....:\t"+a.getNomeCurso()+
						  				  "\nCAmpus...:\t"+a.getCampus()+
						  				  "\nPeriodo..:\t"+a.getPeriodo()+
						  				  "\n");
					}
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			
			}
		});
		mnNewMenu2.add(mntmNewMenuItem25);
		
// ************************************************************************************************************************************

		JMenu mnNewMenu3 = new JMenu("Disciplina");
		menuBar.add(mnNewMenu3);

		JMenuItem mntmNewMenuItem31 = new JMenuItem("Salvar");
		mntmNewMenuItem31.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem31.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// salvar - notas e faltas
				boletim = new Boletim();
				boletim.setSemestre((String) cmbSemestre4.getSelectedItem());
				boletim.setFaltas(Integer.parseInt(edtFalta4.getText()));
				boletim.setNota(Float.parseFloat(edtNota4.getText()));
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					bdao.salvarBoletim(boletim);
					JOptionPane.showMessageDialog(null,"Boletim salvo com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}

			}
		});
		mnNewMenu3.add(mntmNewMenuItem31);

		JMenuItem mntmNewMenuItem32 = new JMenuItem("Consultar");
		mntmNewMenuItem32.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem32.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// Consultar - notas e faltas
				boletim = new Boletim();
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					boletim = bdao.consultaBoletim(boletim);
					edtRgm4.setText(String.valueOf(boletim.getfkAlunoRGM()));
					edtDisciplina4.setText(String.valueOf(boletim.getfkIdDisciplina()));
					edtNota4.setText(String.valueOf(boletim.getNota()));
					edtFalta4.setText(String.valueOf(boletim.getFaltas()));
					cmbSemestre4.setToolTipText(boletim.getSemestre());
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}

			}
		});
		mnNewMenu3.add(mntmNewMenuItem32);

		JMenuItem mntmNewMenuItem33 = new JMenuItem("Alterar");
		mntmNewMenuItem33.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem33.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

			//  ----------------------------------------------------------------------------------------------------------------------------------------------------------
				// Alterar - notas e faltas
				boletim.setSemestre((String) cmbSemestre4.getSelectedItem());
				boletim.setFaltas(Integer.parseInt(edtFalta4.getText()));
				boletim.setNota(Float.parseFloat(edtNota4.getText()));
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));

				try {
					bdao = new BoletimDAO();
					bdao.alterarBoletim(boletim);
					JOptionPane.showMessageDialog(null, "Boletim sobrescrito com sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1);
				}
			}
		});
		mnNewMenu3.add(mntmNewMenuItem33);

		JMenuItem mntmNewMenuItem34 = new JMenuItem("Deletar");
		mntmNewMenuItem34.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem34.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

					//------------------------------------------------------------------------------------------------------------------------------------------------------------------------
				// excluir - notas e faltas
				boletim = new Boletim();
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					bdao.excluirBoletim(boletim);
					JOptionPane.showMessageDialog(null, "Boletim excluido com sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1);
				}

			}
		});
		mnNewMenu3.add(mntmNewMenuItem34);

		
		JMenuItem mntmNewMenuItem35 = new JMenuItem("Listar");
		mntmNewMenuItem35.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK | InputEvent.ALT_DOWN_MASK));
		mntmNewMenuItem35.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// listar - Disciplina
				try {
					ddao = new DisciplinaDAO();
					List <Disciplina> disciplina = ddao.todasDisciplinas();
					// popular a tela
					for(Disciplina a: disciplina) {
						txtListar3.append("\nId.......:\t"+a.getIdDisciplina()+
										  "\nNome.....:\t"+a.getNomeDisciplina()+
						  				  "\nCurso....:\t"+a.getfk_curso_idCurso()+
						  				  "\n");
					}
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}

			}
		});
		mnNewMenu3.add(mntmNewMenuItem35);
		
		
//************************************************************************************************************************************
		JMenu mnNewMenu4 = new JMenu("Notas e Faltas");
		menuBar.add(mnNewMenu4);
		
		JMenuItem mntmNewMenuItem_41 = new JMenuItem("Salvar");
		mntmNewMenuItem_41.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_S, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
		mntmNewMenuItem_41.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// salvar - notas e faltas
				boletim = new Boletim();
				boletim.setSemestre((String) cmbSemestre4.getSelectedItem());
				boletim.setFaltas(Integer.parseInt(edtFalta4.getText()));
				boletim.setNota(Float.parseFloat(edtNota4.getText()));
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					bdao.salvarBoletim(boletim);
					JOptionPane.showMessageDialog(null,"Boletim salvo com Sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			}
		});
		mnNewMenu4.add(mntmNewMenuItem_41);
		
		JMenuItem mntmNewMenuItem_42 = new JMenuItem("Alterar");
		mntmNewMenuItem_42.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_A, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
		mntmNewMenuItem_42.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					//  ----------------------------------------------------------------------------------------------------------------------------------------------------------
				// Alterar - notas e faltas
				boletim.setSemestre((String) cmbSemestre4.getSelectedItem());
				boletim.setFaltas(Integer.parseInt(edtFalta4.getText()));
				boletim.setNota(Float.parseFloat(edtNota4.getText()));
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
							
				try {
					bdao = new BoletimDAO();
					bdao.alterarBoletim(boletim);
					JOptionPane.showMessageDialog(null, "Boletim sobrescrito com sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1);
				}
			}
		});
		mnNewMenu4.add(mntmNewMenuItem_42);
		
		JMenuItem mntmNewMenuItem_43 = new JMenuItem("Consultar");
		mntmNewMenuItem_43.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_W, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
		mntmNewMenuItem_43.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// Consultar - notas e faltas
				boletim = new Boletim();
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					boletim = bdao.consultaBoletim(boletim);
					edtRgm4.setText(String.valueOf(boletim.getfkAlunoRGM()));
					edtDisciplina4.setText(String.valueOf(boletim.getfkIdDisciplina()));
					edtNota4.setText(String.valueOf(boletim.getNota()));
					edtFalta4.setText(String.valueOf(boletim.getFaltas()));
					cmbSemestre4.setToolTipText(boletim.getSemestre());
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}
			}
		});
		mnNewMenu4.add(mntmNewMenuItem_43);
		
		JMenuItem mntmNewMenuItem_44 = new JMenuItem("Excluir");
		mntmNewMenuItem_44.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_Q, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
		mntmNewMenuItem_44.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
					//------------------------------------------------------------------------------------------------------------------------------------------------------------------------
				// excluir - notas e faltas
				boletim = new Boletim();
				boletim.setfkAlunoRGM(Integer.parseInt(edtRgm4.getText()));
				boletim.setfkIdDisciplina(Integer.parseInt(edtDisciplina4.getText()));
				
				try {
					bdao = new BoletimDAO();
					bdao.excluirBoletim(boletim);
					JOptionPane.showMessageDialog(null, "Boletim excluido com sucesso");
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null, e1);
				}
			}
		});
		mnNewMenu4.add(mntmNewMenuItem_44);
		
		JMenuItem mntmNewMenuItem45 = new JMenuItem("Listar");
		mntmNewMenuItem45.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_L, InputEvent.CTRL_DOWN_MASK | InputEvent.SHIFT_DOWN_MASK));
		mntmNewMenuItem45.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {

					//----------------------------------------------------------------------------------------------------------------------------------------------------
				// listar - notas e faltas

				aluno = new Aluno();
				disciplina = new Disciplina();
				
				try {
					adao = new AlunoDAO();
					ddao = new DisciplinaDAO();
					bdao = new BoletimDAO();
					List <Boletim> boletim = bdao.todosBoletins();
					// popular a tela
					for(Boletim a: boletim) {
						aluno = adao.consultaAluno(a.getfkAlunoRGM());
						disciplina = ddao.consultaDisciplina(a.getfkIdDisciplina());
						txtListar4.append("\nRGM.......:\t"+a.getfkAlunoRGM()+
										  "\nAluno.....:\t"+aluno.getNome()+
						  				  "\nMatéria...:\t"+disciplina.getNomeDisciplina()+
						  				  "\nSemestre..:\t"+a.getSemestre()+
						  				  "\nNota......:\t"+String.valueOf(a.getNota())+
						  				  "\nFalats....:\t"+String.valueOf(a.getFaltas())+
						  				  "\n");
					}
					adao.fecharConexao();	// como os consultar nome de ambos acima estam em um loop, eu precisei encerrar a conexão de uma outra aneira, à parte com um método feito para isso
					ddao.fecharConexao();
				} catch (Exception e1) {
					JOptionPane.showMessageDialog(null,e1.getMessage());
				}

			}
		});
		mnNewMenu4.add(mntmNewMenuItem45);
		
	//************************************************************************************************************************************
		
		JMenu mnNewMenu_5 = new JMenu("Ajuda");
		menuBar.add(mnNewMenu_5);
		
		JMenuItem mntmNewMenuItem_3_2 = new JMenuItem("Sobre");
		mntmNewMenuItem_3_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				//===================
				JOptionPane.showMessageDialog(null,"Informações do Menu");
				//===================
			};
		});
		mnNewMenu_5.add(mntmNewMenuItem_3_2);
		getContentPane().setLayout(null);

	};
	
}
