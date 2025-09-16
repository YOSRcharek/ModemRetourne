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

public class ajouterModem extends JFrame {

	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private JTextField textField_2;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ajouterModem frame = new ajouterModem();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	Connection cnx=null;
	private JTextField textField_3;
	/**
	 * Create the frame.
	 */
	public ajouterModem() {
		cnx=connexion.dbConnect();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 561, 467);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblAjouterContrat = new JLabel("Ajouter modem");
		lblAjouterContrat.setForeground(Color.BLUE);
		lblAjouterContrat.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblAjouterContrat.setBounds(158, 10, 228, 35);
		contentPane.add(lblAjouterContrat);
		
		JLabel lblNewLabel_1_2 = new JLabel("Reference :");
		lblNewLabel_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(122, 122, 115, 24);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Vitesse:");
		lblNewLabel_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_2.setBounds(122, 190, 95, 23);
		contentPane.add(lblNewLabel_1_1_2);
		
		textField = new JTextField();
		textField.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField.setColumns(10);
		textField.setBounds(260, 118, 163, 35);
		contentPane.add(textField);
		
		JLabel lblNewLabel_1_1_1_2 = new JLabel("Modele :");
		lblNewLabel_1_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2.setBounds(122, 257, 81, 22);
		contentPane.add(lblNewLabel_1_1_1_2);
		textField_1 = new JTextField();
		textField_1.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_1.setColumns(10);
		textField_1.setBounds(260, 185, 163, 35);
		contentPane.add(textField_1);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_2.setColumns(10);
		textField_2.setBounds(260, 252, 163, 35);
		contentPane.add(textField_2);
		
		JButton btnNewButton_1 = new JButton("Suite ->");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
             try {                 	 
            	 
                    String resultSet2 = "insert into modem(reference,vitesse,type,modele)values(?,?,?,?)";
                    PreparedStatement pS = cnx.prepareStatement(resultSet2);

               
                        pS.setString(1,textField.getText() );
                        pS.setString(2,textField_1.getText() );
                        pS.setString(3,textField_2.getText() );
                        pS.setString(4,textField_3.getText() );
                        pS.execute();
                       
                  
                     JOptionPane.showMessageDialog(null,"Data saved");
                        pS.close();

     		 
     	}catch(Exception exc) {
     		JOptionPane.showMessageDialog(null,exc);
     	}
             ajouter client =new ajouter();
         	client.setVisible(true);
			}
		});
		btnNewButton_1.setForeground(Color.BLUE);
		btnNewButton_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnNewButton_1.setBounds(402, 379, 145, 35);
		contentPane.add(btnNewButton_1);
		
		textField_3 = new JTextField();
		textField_3.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_3.setColumns(10);
		textField_3.setBounds(260, 327, 163, 35);
		contentPane.add(textField_3);
		
		JLabel lblNewLabel_1_1_1_2_1 = new JLabel("Type :");
		lblNewLabel_1_1_1_2_1.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_1_1_2_1.setBounds(122, 332, 81, 22);
		contentPane.add(lblNewLabel_1_1_1_2_1);
		
		
	}
}
