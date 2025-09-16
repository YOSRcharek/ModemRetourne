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

public class modifierContrat extends JFrame {

	private JPanel contentPane;
	private JTextField textField_5;
	private JTextField textField_7;
	private JTextField textField_8;
	private JTextField textField_9;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					modifierContrat frame = new modifierContrat();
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
	public modifierContrat() {
		cnx=connexion.dbConnect();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 610, 484);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("OK");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					String id=textField_5.getText();
					String DateFin=textField_8.getText();
					
					String DateDebut=textField_9.getText();
					String type=textField_7.getText();
					
					    String res = "Update contrat set dateContrat='"+DateDebut+"', dateFinContrat='"+DateFin+"', Type='"+type+"'where idContrat='"+id+"'";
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
		btnNewButton.setBounds(361, 360, 145, 35);
		contentPane.add(btnNewButton);
		
		JLabel lblDonnerIdcontrat = new JLabel("Donner idContrat :");
		lblDonnerIdcontrat.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblDonnerIdcontrat.setBounds(64, 64, 156, 35);
		contentPane.add(lblDonnerIdcontrat);
		
		textField_5 = new JTextField();
		textField_5.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_5.setColumns(10);
		textField_5.setBounds(237, 64, 161, 35);
		contentPane.add(textField_5);
		
		JLabel lblModifierContrat = new JLabel("Modifier contrat");
		lblModifierContrat.setForeground(Color.BLUE);
		lblModifierContrat.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblModifierContrat.setBounds(196, 10, 286, 35);
		contentPane.add(lblModifierContrat);
		
		JLabel lblNewLabel_1_2 = new JLabel("Date Debut :");
		lblNewLabel_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(97, 146, 115, 24);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Date Fin :");
		lblNewLabel_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_2.setBounds(97, 213, 95, 23);
		contentPane.add(lblNewLabel_1_1_2);
		
		textField_7 = new JTextField();
		textField_7.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_7.setColumns(10);
		textField_7.setBounds(235, 275, 163, 35);
		contentPane.add(textField_7);
		
		JLabel lblNewLabel_1_1_1_2 = new JLabel("Type :");
		lblNewLabel_1_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2.setBounds(97, 280, 81, 22);
		contentPane.add(lblNewLabel_1_1_1_2);
		
		textField_8 = new JTextField("0000-00-00");
		textField_8.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_8.setColumns(10);
		textField_8.setBounds(237, 208, 163, 35);
		contentPane.add(textField_8);
		
		textField_9 = new JTextField("0000-00-00");
		textField_9.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_9.setColumns(10);
		textField_9.setBounds(237, 142, 163, 35);
		contentPane.add(textField_9);
	}

}
