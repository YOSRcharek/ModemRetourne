package modem;


import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ajouterAb extends JFrame {

	private JPanel contentPane;
	private JTextField textField_1;
	private JTextField textField_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ajouterAb frame = new ajouterAb();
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
	public ajouterAb() {
		cnx=connexion.dbConnect();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 701, 456);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblAjouterAbonnement = new JLabel("Ajouter abonnement");
		lblAjouterAbonnement.setForeground(Color.BLUE);
		lblAjouterAbonnement.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblAjouterAbonnement.setBounds(220, 28, 286, 35);
		contentPane.add(lblAjouterAbonnement);
		
		JLabel lblNewLabel_1_2 = new JLabel("Date Debut :");
		lblNewLabel_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(205, 136, 115, 24);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Prix :");
		lblNewLabel_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_2.setBounds(205, 204, 95, 23);
		contentPane.add(lblNewLabel_1_1_2);
		textField_1 = new JTextField(0000-00-00);
		textField_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(343, 199, 163, 35);
		contentPane.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setText("0000-00-00");
		textField_2.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_2.setColumns(10);
		textField_2.setBounds(343, 132, 163, 35);
		contentPane.add(textField_2);
		
		JButton btnNewButton_1 = new JButton("Fermer");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
try {                 	 
       
 
                    String resultSet3 = "insert into abonnement(dateDebut,prix,idClient,idContrat)values(?,?,?,?)";
                    PreparedStatement pS = cnx.prepareStatement(resultSet3);

                    Statement state = cnx.createStatement();
             	      ResultSet res=state.executeQuery("select idClient from client group by idClient having max(idClient)");
             	     Statement state1 = cnx.createStatement();
             	      ResultSet res1=state1.executeQuery("select idContrat from contrat group by idContrat having max(idContrat)");  
             	     
             	     pS.setString(1,textField_2.getText() );
                        pS.setString(2,textField_1.getText() );
                        while(res.next()) {
                      	     pS.setString(3,res.getString("idClient"));
                      	    } 
                        while(res1.next()) {
                     	     pS.setString(4,res1.getString("idcontrat"));
                     	    }
                        pS.execute();
                       
                  
                     JOptionPane.showMessageDialog(null,"Data saved");
            
     	
     		 
     	}catch(Exception exc) {
     		JOptionPane.showMessageDialog(null,exc);
     	}
				
			}
		});
		btnNewButton_1.setForeground(Color.BLUE);
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1.setBounds(455, 374, 145, 35);
		contentPane.add(btnNewButton_1);
		
	
	}

}
