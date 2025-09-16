package modem;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.proteanit.sql.DbUtils;

import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.Image;
import java.awt.Color;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.JTextPane;
import javax.swing.JRadioButton;
import java.awt.SystemColor;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class technique extends JFrame {

	private JPanel contentPane;
	private JTable table;
	private JTextField textField_2;
	private int resoudre;
	private static  String user;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					technique frame = new technique(user);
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
	 * @return 
	 */
	
	public void actualiser() {
		try {
		Statement state = cnx.createStatement();
  	    ResultSet res=state.executeQuery("select * from technique ");
  	    table.setModel(DbUtils.resultSetToTableModel(res));
  	    }catch(Exception exc) {
  	    	exc.printStackTrace();
  	    }
	}
	
	
	
	public technique(String user) {
		cnx=connexion.dbConnect();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 981, 729);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblGestionDePanne = new JLabel("Gestion de Panne");
		lblGestionDePanne.setForeground(Color.BLUE);
		lblGestionDePanne.setFont(new Font("Tahoma", Font.BOLD, 27));
		lblGestionDePanne.setBounds(278, 28, 263, 35);
		contentPane.add(lblGestionDePanne);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(36, 114, 921, 91);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
		 
		  JLabel lblNewLabel_16 = new JLabel("");
      	  lblNewLabel_16.setForeground(Color.ORANGE);
      	  Image img = new ImageIcon(this.getClass().getResource("/login (4).png")).getImage();
		  lblNewLabel_16.setIcon(new ImageIcon(img));

      	  lblNewLabel_16.setFont(new Font("Tahoma", Font.BOLD, 20));
      	  lblNewLabel_16.setBounds(751, 0, 64, 47);
      	  contentPane.add(lblNewLabel_16);
      	  
		
		 JLabel text = new JLabel("New label");
   	  text.setForeground(SystemColor.desktop);
   	  text.setFont(new Font("Tahoma", Font.BOLD, 20));
   	  text.setBounds(816, 10, 163, 26);
   	
   	
	    
	    try {
	    	Statement state = cnx.createStatement();
    		
    	    ResultSet res7=state.executeQuery("select * from technicien where idtechnicien='"+user+"'");
    	   while(res7.next()) {
   	    	
   	    	
   	    	text.setText(res7.getString("prenom")+" "+res7.getString("nom"));
   			
   	        }
	    
	    
	    }catch(Exception exc) {
   		exc.printStackTrace();
   	}
	    contentPane.add(text);
		
		
		
		
         try {
      	
      		Statement state = cnx.createStatement();
      	    ResultSet res=state.executeQuery("select * from technique ");
      	    table.setModel(DbUtils.resultSetToTableModel(res));
      	
      	    
      	}catch(Exception exc) {
      		exc.printStackTrace();
      	}
		
		
		
		
		JLabel lblNewLabel_1 = new JLabel("Lister les probl\u00E9mes des modems :");
		lblNewLabel_1.setForeground(Color.BLUE);
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_1.setBounds(40, 73, 378, 32);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Saisir des probl\u00E9mes detect\u00E9es:");
		lblNewLabel_1_1.setForeground(Color.BLUE);
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.BOLD, 18));
		lblNewLabel_1_1.setBounds(36, 215, 378, 32);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Numero Serie:");
		lblNewLabel_1_2.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(46, 257, 146, 24);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Probl\u00E9mes :");
		lblNewLabel_1_1_2.setFont(new Font("Dialog", Font.PLAIN, 22));
		lblNewLabel_1_1_2.setBounds(40, 350, 119, 23);
		contentPane.add(lblNewLabel_1_1_2);
		
		textField_2 = new JTextField();
		textField_2.setFont(new Font("Dialog", Font.PLAIN, 18));
		textField_2.setColumns(10);
		textField_2.setBounds(186, 257, 146, 34);
		contentPane.add(textField_2);
		
		JLabel lblNewLabel_1_1_2_1 = new JLabel("Resoudre :");
		lblNewLabel_1_1_2_1.setFont(new Font("Dialog", Font.PLAIN, 22));
		lblNewLabel_1_1_2_1.setBounds(38, 621, 119, 23);
		contentPane.add(lblNewLabel_1_1_2_1);
		
		
		
		JTextPane textPane = new JTextPane();
		textPane.setBounds(186, 301, 341, 117);
		contentPane.add(textPane);
		
		JRadioButton r1 = new JRadioButton("oui");
		r1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			resoudre=1;
			}
		});
		r1.setFont(new Font("Tahoma", Font.PLAIN, 17));
		r1.setBounds(200, 624, 76, 21);
		contentPane.add(r1);
		
		JRadioButton r2 = new JRadioButton("non");
		r2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				resoudre=0;
			}
		});
		r2.setFont(new Font("Tahoma", Font.PLAIN, 17));
		r2.setBounds(276, 624, 76, 21);
		contentPane.add(r2);
		
		JLabel lblNewLabel_1_1_2_2 = new JLabel("Commentaires :");
		lblNewLabel_1_1_2_2.setFont(new Font("Dialog", Font.PLAIN, 22));
		lblNewLabel_1_1_2_2.setBounds(31, 458, 161, 23);
		contentPane.add(lblNewLabel_1_1_2_2);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Trait\u00E9", "En cours", "Bloqu\u00E9"}));
		comboBox.setBackground(Color.WHITE);
		comboBox.setToolTipText("");
		comboBox.setForeground(Color.BLACK);
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 17));
		comboBox.setBounds(196, 568, 163, 35);
		contentPane.add(comboBox);
		
		
		JTextPane textPane_1 = new JTextPane();
		textPane_1.setBounds(186, 428, 341, 117);
		contentPane.add(textPane_1);
		JButton btnAjouter = new JButton("Ajouter");
		btnAjouter.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					
					String num=textField_2.getText();
					
					String commentaire=textPane_1.getText();
					String probleme=textPane.getText();
					String etat=comboBox.getSelectedItem().toString();
					
String res = "Update technique set commentaire='"+commentaire+"', problemes='"+probleme+"', etat='"+etat+"',resoudre='"+resoudre+"'where numS='"+num+"'";
                        PreparedStatement pS = cnx.prepareStatement(res);
                     
                        pS.execute();
                        
                        JOptionPane.showMessageDialog(null,"Data Updated");
                        pS.close();
				}
				catch(Exception exc) {
		     		JOptionPane.showMessageDialog(null,exc);
		     	}
				actualiser();
			}
		});
		btnAjouter.setForeground(Color.BLUE);
		btnAjouter.setFont(new Font("Tahoma", Font.BOLD, 18));
		btnAjouter.setBounds(424, 657, 145, 35);
		contentPane.add(btnAjouter);
		
		JLabel lblNewLabel_1_1_2_1_1 = new JLabel("Etat :");
		lblNewLabel_1_1_2_1_1.setFont(new Font("Dialog", Font.PLAIN, 22));
		lblNewLabel_1_1_2_1_1.setBounds(36, 580, 119, 23);
		contentPane.add(lblNewLabel_1_1_2_1_1);
		
		
		
	}
}
