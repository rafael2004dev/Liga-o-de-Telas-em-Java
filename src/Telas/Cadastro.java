package Telas;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class Cadastro extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtproduto;
	private JTextField txtnome;
	private JTextField txtpreco;
	private JTextField txtquantidade;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Cadastro frame = new Cadastro();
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
	public Cadastro() {
		setTitle("Cadastro");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 652, 513);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("CADASTRO DO PRODUTO");
		lblNewLabel.setForeground(new Color(0, 0, 0));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel.setBounds(208, 26, 203, 19);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("ID_PRODUTO:");
		lblNewLabel_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1.setBounds(109, 70, 135, 25);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("NOME:");
		lblNewLabel_1_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1_1.setBounds(109, 122, 135, 25);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("PREÇO:");
		lblNewLabel_1_1_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1_1_1.setBounds(109, 168, 135, 25);
		contentPane.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("QUANTIDADE:");
		lblNewLabel_1_1_1_1.setForeground(new Color(0, 0, 0));
		lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.BOLD, 15));
		lblNewLabel_1_1_1_1.setBounds(109, 216, 135, 25);
		contentPane.add(lblNewLabel_1_1_1_1);
		
		txtproduto = new JTextField();
		txtproduto.setBounds(254, 75, 135, 18);
		contentPane.add(txtproduto);
		txtproduto.setColumns(10);
		
		txtnome = new JTextField();
		txtnome.setColumns(10);
		txtnome.setBounds(254, 127, 135, 18);
		contentPane.add(txtnome);
		
		txtpreco = new JTextField();
		txtpreco.setColumns(10);
		txtpreco.setBounds(254, 173, 135, 18);
		contentPane.add(txtpreco);
		
		txtquantidade = new JTextField();
		txtquantidade.setColumns(10);
		txtquantidade.setBounds(254, 221, 135, 18);
		contentPane.add(txtquantidade);
		
		JLabel lblNewLabel_2 = new JLabel("==============================");
		lblNewLabel_2.setForeground(new Color(255, 255, 255));
		lblNewLabel_2.setBounds(192, 48, 219, 12);
		contentPane.add(lblNewLabel_2);
		
		JLabel lblNewLabel_2_1 = new JLabel("================================================================================");
		lblNewLabel_2_1.setForeground(Color.WHITE);
		lblNewLabel_2_1.setBounds(98, 454, 618, 12);
		contentPane.add(lblNewLabel_2_1);
		
		JButton btnNewButton_1 = new JButton("");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					
					Class.forName("com.mysql.cj.jdbc.Driver");
					Connection conexao = DriverManager.getConnection("jdbc:mysql://localhost:3306/papelaria","root","123456789");
					
					int quantidade,id_produto;
					String nome;
					float preco;
					

					nome = txtnome.getText();
					quantidade = Integer.parseInt(txtquantidade.getText());
					id_produto = Integer.parseInt(txtproduto.getText());
					preco = Float.parseFloat(txtpreco.getText());
					
					String inserir;
					inserir="insert into produto(id_produto,nome,preco,quantidade) values (?,?,?,?)";
					PreparedStatement statement =conexao.prepareStatement(inserir);
					
					statement.setInt(1, id_produto);
					statement.setString(2, nome);
					statement.setFloat(3,preco);
					statement.setInt(4, quantidade);
					
					int resultado;
					resultado=statement.executeUpdate();
					
					if(resultado>0) {
						JOptionPane.showMessageDialog(null, "Produto Cadastrado com Sucesso!");
					}
					else {
						JOptionPane.showMessageDialog(null, "Erro de Cadastro!");
					}
					
					} catch(Exception erro) {
						erro.printStackTrace();
						JOptionPane.showMessageDialog(null,"Erro de Conexão");
					}
			}
		});
		btnNewButton_1.setIcon(new ImageIcon("C:\\Users\\Rafael\\Downloads\\note_15118163.png"));
		btnNewButton_1.setBounds(109, 251, 117, 67);
		contentPane.add(btnNewButton_1);
		
		JButton btnLimpar_1 = new JButton("");
		btnLimpar_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				txtproduto.setText("");
				txtnome.setText("");
				txtquantidade.setText("");
				txtpreco.setText("");
				
			}
		});
		btnLimpar_1.setIcon(new ImageIcon("C:\\Users\\Rafael\\Downloads\\broom_5124052.png"));
		btnLimpar_1.setBounds(272, 255, 117, 67);
		contentPane.add(btnLimpar_1);
		
		JPanel panel = new JPanel();
		panel.setLayout(null);
		panel.setBackground(new Color(0, 128, 192));
		panel.setBounds(0, -12, 95, 512);
		contentPane.add(panel);

	}
}
