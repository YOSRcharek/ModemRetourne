package modem;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import java.awt.Color;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;

public class probleme extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;
	private JTextField textField_3;
	private static  String user;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					probleme frame = new probleme(user);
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
	Connection cnx=null;	

	public probleme(String user) {
		cnx=connexion.dbConnect();
		
	
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 688, 390);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Modele :");
		lblNewLabel_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(169, 91, 88, 13);
		contentPane.add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField.setColumns(10);
		textField.setBounds(315, 79, 146, 37);
		contentPane.add(textField);
		
		JLabel lblNewLabel_1_1 = new JLabel("Panne :");
		lblNewLabel_1_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1_1.setBounds(169, 144, 72, 13);
		contentPane.add(lblNewLabel_1_1);
		
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(315, 126, 213, 49);
		contentPane.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_2.setColumns(10);
		textField_2.setBounds(315, 185, 146, 30);
		contentPane.add(textField_2);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_3.setColumns(10);
		textField_3.setBounds(315, 226, 146, 30);
		contentPane.add(textField_3);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Date :");
		lblNewLabel_1_1_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1_1_1.setBounds(169, 194, 88, 13);
		contentPane.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Niveau urgence :");
		lblNewLabel_1_1_1_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		lblNewLabel_1_1_1_1.setBounds(169, 231, 146, 21);
		contentPane.add(lblNewLabel_1_1_1_1);
		
		JLabel lblSignalerUnePanne = new JLabel("Signaler une  Panne");
		lblSignalerUnePanne.setForeground(Color.BLUE);
		lblSignalerUnePanne.setFont(new Font("Tahoma", Font.BOLD, 27));
		lblSignalerUnePanne.setBounds(192, 10, 312, 35);
		contentPane.add(lblSignalerUnePanne);
		
		JButton btnNewButton = new JButton("Signaler");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
                   try {
                   
                   String resultSet1 = "insert into technique(materiel,panne,dateAffectation,niveauUrgence,nom)values(?,?,?,?,?)";
                   PreparedStatement pS = cnx.prepareStatement(resultSet1);
                     Statement state = cnx.createStatement();
               	      ResultSet res=state.executeQuery("select nom from client  where idClient='"+user+"' ");
              
                       pS.setString(1,textField.getText() );
                       pS.setString(2,textField_1.getText() );
                       pS.setString(3,textField_2.getText() );
                       pS.setString(4,textField_3.getText() );
                     
               	    
               	    while(res.next()) {
               	     pS.setString(5,res.getString("nom"));
               	    } 
                       
                       pS.execute();
                       JOptionPane.showMessageDialog(null,"Data saved");
                       pS.close();
    	
    		 
    	}catch(Exception exc) {
    		JOptionPane.showMessageDialog(null,exc);
    	}
                   
                   
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 14));
		btnNewButton.setForeground(Color.BLUE);
		btnNewButton.setBounds(506, 295, 109, 37);
		contentPane.add(btnNewButton);
	}}

