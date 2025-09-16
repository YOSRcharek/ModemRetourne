package modem;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class modifierClient extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;
	private JTextField textField_5;
	private JTextField textField_6;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					modifierClient frame = new modifierClient();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	Connection cnx=null;
	/**
	 * Create the frame.
	 */
	public modifierClient() {
		cnx=connexion.dbConnect();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 651, 515);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("CIN :");
		lblNewLabel_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(185, 129, 50, 20);
		contentPane.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField.setColumns(10);
		textField.setBounds(268, 122, 145, 35);
		contentPane.add(textField);
		
		JLabel lblNewLabel_1_1 = new JLabel("Nom :");
		lblNewLabel_1_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1_1.setBounds(185, 176, 50, 13);
		contentPane.add(lblNewLabel_1_1);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(268, 167, 145, 41);
		contentPane.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_2.setColumns(10);
		textField_2.setBounds(268, 218, 145, 36);
		contentPane.add(textField_2);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_3.setColumns(10);
		textField_3.setBounds(268, 264, 145, 36);
		contentPane.add(textField_3);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Prenom :");
		lblNewLabel_1_1_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1_1_1.setBounds(185, 227, 88, 13);
		contentPane.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Adresse :");
		lblNewLabel_1_1_1_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1_1_1_1.setBounds(185, 276, 88, 13);
		contentPane.add(lblNewLabel_1_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1_1 = new JLabel("Email :");
		lblNewLabel_1_1_1_1_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1_1_1_1_1.setBounds(185, 322, 88, 13);
		contentPane.add(lblNewLabel_1_1_1_1_1);
		
		textField_4 = new JTextField();
		textField_4.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_4.setColumns(10);
		textField_4.setBounds(268, 310, 145, 35);
		contentPane.add(textField_4);
		
		JButton btnNewButton = new JButton("OK");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					String id=textField_5.getText();
					String cin=textField.getText();
					
					String nom=textField_1.getText();
					String prenom=textField_2.getText();
					String adresse=textField_3.getText();
					String mail=textField_4.getText();
					String idmodem=textField_6.getText();
String res = "Update client set CIN='"+cin+"', nom='"+nom+"',prenom='"+prenom+"',adresse='"+adresse+"', email='"+mail+"',idmodem='"+idmodem+"'where idClient='"+id+"'";
                        PreparedStatement pS = cnx.prepareStatement(res);
                       
                        pS.execute();
                        
                        JOptionPane.showMessageDialog(null,"Data Updated");
                        pS.close();
				}
				catch(Exception exc) {
		     		JOptionPane.showMessageDialog(null,exc);
		     	}
					
				
			}
		});
		btnNewButton.setForeground(Color.BLUE);
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton.setBounds(436, 433, 145, 35);
		contentPane.add(btnNewButton);
		
		JLabel lblNewLabel = new JLabel("Donner idClient :");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblNewLabel.setBounds(79, 64, 156, 35);
		contentPane.add(lblNewLabel);
		
		textField_5 = new JTextField();
		textField_5.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_5.setColumns(10);
		textField_5.setBounds(252, 64, 161, 35);
		contentPane.add(textField_5);
		
		textField_6 = new JTextField();
		textField_6.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_6.setColumns(10);
		textField_6.setBounds(268, 355, 145, 35);
		contentPane.add(textField_6);
		
		JLabel lblNewLabel_1_1_1_1_1_1 = new JLabel("idModem :");
		lblNewLabel_1_1_1_1_1_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1_1_1_1_1_1.setBounds(170, 377, 88, 13);
		contentPane.add(lblNewLabel_1_1_1_1_1_1);
		
		JLabel lblModifierLaTable = new JLabel("Modifier client");
		lblModifierLaTable.setForeground(Color.BLUE);
		lblModifierLaTable.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblModifierLaTable.setBounds(211, 10, 286, 35);
		contentPane.add(lblModifierLaTable);
	}
}
