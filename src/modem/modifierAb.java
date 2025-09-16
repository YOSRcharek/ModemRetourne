package modem;

import java.awt.BorderLayout;
import java.awt.EventQueue;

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
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class modifierAb extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private JTextField textField_4;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					modifierAb frame = new modifierAb();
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


	public modifierAb() {
		cnx=connexion.dbConnect();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 630, 537);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblModifierAbonnement = new JLabel("Modifier abonnement");
		lblModifierAbonnement.setForeground(Color.BLUE);
		lblModifierAbonnement.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblModifierAbonnement.setBounds(174, 10, 286, 35);
		contentPane.add(lblModifierAbonnement);
		
		JLabel lblNewLabel_1_2 = new JLabel("Date Debut :");
		lblNewLabel_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(154, 162, 115, 24);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Prix :");
		lblNewLabel_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 22));
		lblNewLabel_1_1_2.setBounds(154, 230, 95, 23);
		contentPane.add(lblNewLabel_1_1_2);
		
		textField = new JTextField(10);
		textField.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField.setBounds(292, 225, 163, 35);
		contentPane.add(textField);
		
		textField_1 = new JTextField();
		textField_1.setText("0000-00-00");
		textField_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(292, 158, 163, 35);
		contentPane.add(textField_1);
		
		JLabel lblDonnerIdabonnement = new JLabel("Donner idAbonnement :");
		lblDonnerIdabonnement.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblDonnerIdabonnement.setBounds(99, 81, 194, 35);
		contentPane.add(lblDonnerIdabonnement);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_2.setColumns(10);
		textField_2.setBounds(299, 81, 161, 35);
		contentPane.add(textField_2);
		
		JLabel lblIdclient = new JLabel(" idClient :");
		lblIdclient.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblIdclient.setBounds(143, 286, 106, 35);
		contentPane.add(lblIdclient);
		
		textField_3 = new JTextField(10);
		textField_3.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_3.setBounds(292, 287, 163, 35);
		contentPane.add(textField_3);
		
		JLabel lblIdcontrat = new JLabel(" idContrat :");
		lblIdcontrat.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblIdcontrat.setBounds(143, 344, 106, 35);
		contentPane.add(lblIdcontrat);
		
		textField_4 = new JTextField(10);
		textField_4.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_4.setBounds(292, 345, 163, 35);
		contentPane.add(textField_4);
		
		JButton btnNewButton = new JButton("OK");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
				
					String id=textField_2.getText();
					
					String date=textField_1.getText();
					String prix=textField.getText();
					String idcontrat=textField_4.getText();
					String idclient=textField_3.getText();
				
					    String res = "Update abonnement set dateDebut='"+date+"', prix='"+prix+"',idclient='"+idclient+"',idcontrat='"+idcontrat+"'where idAbonnement='"+id+"'";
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
		btnNewButton.setBounds(380, 435, 145, 35);
		contentPane.add(btnNewButton);
	}

}
