package modem;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class modifierModem extends JFrame {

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
					modifierModem frame = new modifierModem();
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

	public modifierModem() {
			cnx=connexion.dbConnect();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 643, 547);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton btnNewButton = new JButton("OK");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				try {
					String id=textField.getText();
					String modele=textField_1.getText();
					String vitesse=textField_2.getText();
					String reference=textField_3.getText();
					String type=textField_4.getText();
					
					    String res = "Update modem set modele='"+modele+"',reference='"+reference+"', vitesse='"+vitesse+"', Type='"+type+"'where idModem='"+id+"'";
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
		btnNewButton.setBounds(412, 442, 145, 35);
		contentPane.add(btnNewButton);
		
		JLabel lblDonnerIdmodem = new JLabel("Donner idModem :");
		lblDonnerIdmodem.setFont(new Font("Tahoma", Font.PLAIN, 18));
		lblDonnerIdmodem.setBounds(118, 74, 156, 35);
		contentPane.add(lblDonnerIdmodem);
		
		textField = new JTextField();
		textField.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField.setColumns(10);
		textField.setBounds(291, 74, 161, 35);
		contentPane.add(textField);
		
		JLabel lblModifierModem = new JLabel("Modifier modem");
		lblModifierModem.setForeground(Color.BLUE);
		lblModifierModem.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblModifierModem.setBounds(186, 10, 286, 35);
		contentPane.add(lblModifierModem);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(289, 285, 163, 35);
		contentPane.add(textField_1);
		
		JLabel lblNewLabel_1_1_1_2 = new JLabel("Type :");
		lblNewLabel_1_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2.setBounds(151, 365, 81, 22);
		contentPane.add(lblNewLabel_1_1_1_2);
		
		textField_2 = new JTextField("");
		textField_2.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_2.setColumns(10);
		textField_2.setBounds(291, 218, 163, 35);
		contentPane.add(textField_2);
		
		textField_3 = new JTextField("");
		textField_3.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_3.setColumns(10);
		textField_3.setBounds(291, 152, 163, 35);
		contentPane.add(textField_3);
		
		JLabel lblNewLabel_1_2_1 = new JLabel("Reference :");
		lblNewLabel_1_2_1.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2_1.setBounds(151, 156, 115, 24);
		contentPane.add(lblNewLabel_1_2_1);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Vitesse:");
		lblNewLabel_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_2.setBounds(153, 223, 95, 23);
		contentPane.add(lblNewLabel_1_1_2);
		
		JLabel lblNewLabel_1_1_1_2_1 = new JLabel("Modele :");
		lblNewLabel_1_1_1_2_1.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2_1.setBounds(151, 290, 81, 22);
		contentPane.add(lblNewLabel_1_1_1_2_1);
		
		textField_4 = new JTextField();
		textField_4.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_4.setColumns(10);
		textField_4.setBounds(289, 360, 163, 35);
		contentPane.add(textField_4);
	}

}
