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
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ajouterContrat extends JFrame {

	private JPanel contentPane;
	private JTextField textField_7;
	private JTextField textField;
	private JTextField textField_1;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ajouterContrat frame = new ajouterContrat();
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
	public ajouterContrat() {
		cnx=connexion.dbConnect();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 790, 514);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblAjouterContrat = new JLabel("Ajouter contrat");
		lblAjouterContrat.setBounds(264, 21, 191, 35);
		contentPane.add(lblAjouterContrat);
		lblAjouterContrat.setForeground(Color.BLUE);
		lblAjouterContrat.setFont(new Font("Tahoma", Font.BOLD, 25));
		
		JLabel lblNewLabel_1_2 = new JLabel("Date Debut :");
		lblNewLabel_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(228, 133, 115, 24);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Date Fin :");
		lblNewLabel_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_2.setBounds(228, 201, 95, 23);
		contentPane.add(lblNewLabel_1_1_2);
		
		textField_7 = new JTextField();
		textField_7.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_7.setColumns(10);
		textField_7.setBounds(366, 263, 163, 35);
		contentPane.add(textField_7);
		
		JLabel lblNewLabel_1_1_1_2 = new JLabel("Type :");
		lblNewLabel_1_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2.setBounds(228, 268, 81, 22);
		contentPane.add(lblNewLabel_1_1_1_2);
		
		JButton btnNewButton_1 = new JButton("Suite ->");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {                 	 
                    
                    String resultSet2 = "insert into contrat(dateContrat,dateFinContrat,Type)values(?,?,?)";
                    PreparedStatement pS = cnx.prepareStatement(resultSet2);

               
                        pS.setString(1,textField.getText() );
                        pS.setString(2,textField_1.getText() );
                        pS.setString(3,textField_7.getText() );
                        
                        pS.execute();
                       
                  
                     JOptionPane.showMessageDialog(null,"Data saved");
                        pS.close();
     	
     		 
     	}catch(Exception exc) {
     		JOptionPane.showMessageDialog(null,exc);
     	}
				
				
				ajouterAb abonnement =new ajouterAb();
            	abonnement.setVisible(true);
			}
		});
		btnNewButton_1.setForeground(Color.BLUE);
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1.setBounds(508, 390, 145, 35);
		contentPane.add(btnNewButton_1);
		
		textField = new JTextField("0000-00-00");
		textField.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField.setColumns(10);
		textField.setBounds(366, 196, 163, 35);
		contentPane.add(textField);
		
		textField_1 = new JTextField("0000-00-00");
		textField_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(366, 129, 163, 35);
		contentPane.add(textField_1);
		
		
	}
}
