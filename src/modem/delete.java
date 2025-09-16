package modem;


import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class delete extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					delete frame = new delete();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	Connection cnx=null;
	private JTextField textField_1;
	/**
	 * Create the frame.
	 */
	public delete() {
		Connection cnx=null;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 579, 306);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblSupprimerUnClient = new JLabel("Supprimer un client ");
		lblSupprimerUnClient.setForeground(Color.BLUE);
		lblSupprimerUnClient.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblSupprimerUnClient.setBounds(145, 10, 286, 35);
		contentPane.add(lblSupprimerUnClient);
		
		JLabel lblNewLabel_1_2 = new JLabel("IdClient :");
		lblNewLabel_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(124, 129, 79, 24);
		contentPane.add(lblNewLabel_1_2);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(211, 125, 163, 35);
		contentPane.add(textField_1);
		
		JButton btnNewButton_1 = new JButton("Supprimer");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					 String id=textField_1.getText();
					 String result = "delete from client where idClient="+id;
	                    PreparedStatement pS = cnx.prepareStatement(result);

	                        pS.execute();
	                       
	                  
	                     JOptionPane.showMessageDialog(null,"Data deleted");
	                        pS.close();

					
					
				}catch(Exception exc) {
					JOptionPane.showMessageDialog(null,exc);
				}
				
				
				
			}
		});
		btnNewButton_1.setForeground(Color.BLUE);
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1.setBounds(380, 197, 145, 35);
		contentPane.add(btnNewButton_1);
		
		JLabel lblNewLabel_1_2_1 = new JLabel("Veuillez entrer l'id du client pour supprimer :");
		lblNewLabel_1_2_1.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2_1.setBounds(33, 76, 400, 24);
		contentPane.add(lblNewLabel_1_2_1);
	}

}
