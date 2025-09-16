package modem;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.proteanit.sql.DbUtils;

import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Image;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.Color;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.JSeparator;
import java.awt.Panel;
import javax.swing.JTextPane;
import javax.swing.JTree;
import javax.swing.JSlider;
import java.awt.SystemColor;
import java.awt.Window;

public class client extends JFrame {

	private JPanel contentPane;
	private static  String user;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					client frame = new client(user);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	Connection cnx=null;
	private JTable table;
	
	/**
	 * Create the frame.
	 */
	public client(String user) {
		cnx=connexion.dbConnect();
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 917, 727);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel txt = new JLabel("New label");
		txt.setForeground(SystemColor.desktop);
		txt.setFont(new Font("Tahoma", Font.BOLD, 19));
		txt.setBounds(733, 5, 170, 40);
		
		
		JLabel lblEspaceClient = new JLabel("Espace client :");
		lblEspaceClient.setForeground(SystemColor.textHighlight);
		lblEspaceClient.setFont(new Font("Tahoma", Font.BOLD, 35));
		lblEspaceClient.setBounds(16, 10, 263, 35);
		contentPane.add(lblEspaceClient);
		
		JLabel lblNewLabel_1 = new JLabel("CIN :");
		lblNewLabel_1.setForeground(Color.BLACK);
		lblNewLabel_1.setFont(new Font("Dialog", Font.BOLD, 18));
		lblNewLabel_1.setBounds(60, 132, 50, 13);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Nom :");
		lblNewLabel_1_1.setForeground(Color.BLACK);
		lblNewLabel_1_1.setFont(new Font("Dialog", Font.BOLD, 18));
		lblNewLabel_1_1.setBounds(60, 179, 50, 13);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Prenom :");
		lblNewLabel_1_1_1.setForeground(Color.BLACK);
		lblNewLabel_1_1_1.setFont(new Font("Dialog", Font.BOLD, 18));
		lblNewLabel_1_1_1.setBounds(60, 230, 88, 13);
		contentPane.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Adresse :");
		lblNewLabel_1_1_1_1.setForeground(Color.BLACK);
		lblNewLabel_1_1_1_1.setFont(new Font("Dialog", Font.BOLD, 18));
		lblNewLabel_1_1_1_1.setBounds(60, 279, 88, 13);
		contentPane.add(lblNewLabel_1_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1_1 = new JLabel("Email :");
		lblNewLabel_1_1_1_1_1.setForeground(Color.BLACK);
		lblNewLabel_1_1_1_1_1.setFont(new Font("Dialog", Font.BOLD, 18));
		lblNewLabel_1_1_1_1_1.setBounds(60, 325, 88, 13);
		contentPane.add(lblNewLabel_1_1_1_1_1);
		
		JLabel lblNewLabel = new JLabel("");
		lblNewLabel.setForeground(SystemColor.desktop);
		Image img = new ImageIcon(this.getClass().getResource("/login (4).png")).getImage();
		lblNewLabel.setIcon(new ImageIcon(img));
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 19));
		lblNewLabel.setBounds(668, 0, 64, 51);
		contentPane.add(lblNewLabel);
		
		JLabel t1 = new JLabel("New label");
		t1.setForeground(Color.BLACK);
     			t1.setFont(new Font("Tahoma", Font.ITALIC, 18));
     			t1.setBounds(173, 128, 105, 21);
     	JLabel t2 = new JLabel("New label");
     	t2.setForeground(Color.BLACK);
     			t2.setFont(new Font("Tahoma", Font.ITALIC, 18));
     			t2.setBounds(173, 175, 105, 21);
     			
		JLabel t3 = new JLabel("New label");
		t3.setForeground(Color.BLACK);
		t3.setFont(new Font("Tahoma", Font.ITALIC, 18));
		t3.setBounds(173, 226, 105, 21);		
		
		JLabel t4 = new JLabel("New label");
		t4.setForeground(Color.BLACK);
		t4.setFont(new Font("Tahoma", Font.ITALIC, 18));
		t4.setBounds(173, 271, 126, 21);
		JLabel t5 = new JLabel("New label");
		t5.setForeground(Color.BLACK);
		t5.setFont(new Font("Tahoma", Font.ITALIC, 18));
		t5.setBounds(158, 321, 241, 21);
		JLabel label1 = new JLabel("CIN :");
		label1.setForeground(Color.BLACK);
		label1.setFont(new Font("Dialog", Font.BOLD, 18));
		label1.setBounds(58, 434, 108, 13);
		JLabel label2 = new JLabel("Nom :");
		label2.setForeground(Color.BLACK);
		label2.setFont(new Font("Dialog", Font.BOLD, 18));
		label2.setBounds(58, 478, 98, 13);
		JLabel label3 = new JLabel("Nom :");
		label3.setForeground(Color.BLACK);
		label3.setFont(new Font("Dialog", Font.BOLD, 18));
		label3.setBounds(58, 517, 98, 29);
		JLabel label4 = new JLabel("Nom :");
		label4.setForeground(Color.BLACK);
		label4.setFont(new Font("Dialog", Font.BOLD, 18));
		label4.setBounds(58, 573, 98, 13);
		JLabel t6 = new JLabel("New label");
		t6.setForeground(Color.BLACK);
		t6.setFont(new Font("Tahoma", Font.ITALIC, 18));
		t6.setBounds(188, 434, 105, 21);
		JLabel t7 = new JLabel("New label");
		t7.setForeground(Color.BLACK);
		t7.setFont(new Font("Tahoma", Font.ITALIC, 18));
		t7.setBounds(188, 474, 105, 21);
		JLabel t8 = new JLabel("New label");
		t8.setForeground(Color.BLACK);
		t8.setFont(new Font("Tahoma", Font.ITALIC, 18));
		t8.setBounds(188, 521, 236, 21);
		JLabel t9 = new JLabel("New label");
		t9.setForeground(Color.BLACK);
		t9.setFont(new Font("Tahoma", Font.ITALIC, 18));
		t9.setBounds(188, 569, 208, 21);
		label1.setText("Reference :");
		label2.setText("Vitesse :");
		 label3.setText("Type :");
		 label4.setText("Modele :");
		 JLabel t13 = new JLabel("New label");
			t13.setForeground(Color.BLACK);
			t13.setFont(new Font("Tahoma", Font.ITALIC, 18));
			t13.setBounds(622, 441, 105, 21);

			JLabel t14 = new JLabel("New label");
			t14.setForeground(Color.BLACK);
			t14.setFont(new Font("Tahoma", Font.ITALIC, 18));
			t14.setBounds(622, 491, 105, 21);
			JLabel t11 = new JLabel("New label");
			t11.setForeground(Color.BLACK);
			t11.setFont(new Font("Tahoma", Font.ITALIC, 18));
			t11.setBounds(668, 204, 105, 21);
			JLabel t12 = new JLabel("New label");
			t12.setForeground(Color.BLACK);
			t12.setFont(new Font("Tahoma", Font.ITALIC, 18));
			t12.setBounds(668, 257, 105, 21);
			JLabel t10 = new JLabel("New label");
			t10.setForeground(Color.BLACK);
			t10.setFont(new Font("Tahoma", Font.ITALIC, 18));
			t10.setBounds(668, 153, 105, 21);
		 try {
			  Statement state = cnx.createStatement();
     	    ResultSet res=state.executeQuery("select * from client where idClient='"+user+"'");
     	    while(res.next()) {
     	    	t1.setText(res.getString("cin"));
     	    	t2.setText(res.getString("prenom"));
     	    	t3.setText(res.getString("nom"));
     	    	t4.setText(res.getString("adresse"));
     	    	t5.setText(res.getString("email"));
     	    	txt.setText(res.getString("prenom")+" "+res.getString("nom"));
     	        }
     	   ResultSet res1=state.executeQuery("select * from modem m , client c where c.idmodem=m.idmodem and idClient="+user+"");
     	    while(res1.next()) {
         		  t6.setText(res1.getString("reference"));
         		   t7.setText(res1.getString("vitesse"));
         		   t8.setText(res1.getString("type"));
         		  t9.setText(res1.getString("modele"));  
     	    }
     	   ResultSet res2=state.executeQuery("select * from abonnement where idClient="+user+"");
     	  while(res2.next()) {
     		 t13.setText(res2.getString("dateDebut"));
  	    	t14.setText(res2.getString("prix"));
   	    }
     	 ResultSet res3=state.executeQuery("select * from contrat c, abonnement a where c.idContrat=a.idContrat and idClient="+user+"");
     	 while(res3.next()) {
     		 t10.setText(res3.getString("dateContrat"));
   		   t11.setText(res3.getString("dateFinContrat"));
   		   t12.setText(res3.getString("Type"));
  	    }}
		  catch(Exception e) 
		  {
			  e.printStackTrace();
		  }
			
		 contentPane.add(txt);
		contentPane.add(t1);
     	  contentPane.add(t2);

		
		
		contentPane.add(t3);
		
		
		contentPane.add(t4);
		
		
		contentPane.add(t5);
		
		
		contentPane.add(label1);
		
		
		contentPane.add(label2);
		
		
		contentPane.add(label3);
		
		
		contentPane.add(label4);
		
		
		contentPane.add(t6);
		
		
		contentPane.add(t7);
		
		
		contentPane.add(t8);
		
		
		contentPane.add(t9);
		
		JPanel panel = new JPanel();
		panel.setBackground(SystemColor.activeCaption);
		panel.setBounds(434, 71, 10, 533);
		contentPane.add(panel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(SystemColor.activeCaption);
		panel_1.setBounds(16, 71, 867, 13);
		contentPane.add(panel_1);
		
		JPanel panel_2 = new JPanel();
		panel_2.setBackground(SystemColor.activeCaption);
		panel_2.setBounds(873, 82, 10, 517);
		contentPane.add(panel_2);
		
		JPanel panel_3 = new JPanel();
		panel_3.setBackground(SystemColor.activeCaption);
		panel_3.setBounds(16, 82, 10, 517);
		contentPane.add(panel_3);
		
		JPanel panel_1_1 = new JPanel();
		panel_1_1.setBackground(SystemColor.activeCaption);
		panel_1_1.setBounds(16, 596, 867, 13);
		contentPane.add(panel_1_1);
		
		JLabel lblNewLabel_1_1_1_1_1_1_1_1 = new JLabel("DateDebut :");
		lblNewLabel_1_1_1_1_1_1_1_1.setForeground(Color.BLACK);
		lblNewLabel_1_1_1_1_1_1_1_1.setFont(new Font("Dialog", Font.BOLD, 18));
		lblNewLabel_1_1_1_1_1_1_1_1.setBounds(497, 441, 115, 13);
		contentPane.add(lblNewLabel_1_1_1_1_1_1_1_1);
		
		
		contentPane.add(t13);
		
		JLabel label3_1_1 = new JLabel("Prix :");
		label3_1_1.setForeground(Color.BLACK);
		label3_1_1.setFont(new Font("Dialog", Font.BOLD, 18));
		label3_1_1.setBounds(497, 480, 98, 29);
		contentPane.add(label3_1_1);
		
		contentPane.add(t14);
		
		JLabel lblClientPossedeLe = new JLabel("les informations sur votre modem  :");
		lblClientPossedeLe.setForeground(SystemColor.textHighlight);
		lblClientPossedeLe.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblClientPossedeLe.setBounds(41, 374, 383, 29);
		contentPane.add(lblClientPossedeLe);
		
		JLabel lblAbonnement = new JLabel("Abonnement :");
		lblAbonnement.setForeground(SystemColor.textHighlight);
		lblAbonnement.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblAbonnement.setBounds(454, 374, 383, 29);
		contentPane.add(lblAbonnement);
		
		JLabel lblNewLabel_1_1_1_1_1_1 = new JLabel("Date de Debut :");
		lblNewLabel_1_1_1_1_1_1.setForeground(Color.BLACK);
		lblNewLabel_1_1_1_1_1_1.setFont(new Font("Dialog", Font.BOLD, 18));
		lblNewLabel_1_1_1_1_1_1.setBounds(497, 157, 152, 13);
		contentPane.add(lblNewLabel_1_1_1_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1_1_1_1 = new JLabel("Date de Fin :");
		lblNewLabel_1_1_1_1_1_1_1.setForeground(Color.BLACK);
		lblNewLabel_1_1_1_1_1_1_1.setFont(new Font("Dialog", Font.BOLD, 18));
		lblNewLabel_1_1_1_1_1_1_1.setBounds(497, 208, 115, 13);
		contentPane.add(lblNewLabel_1_1_1_1_1_1_1);
		
		JLabel label3_1 = new JLabel("Type :");
		label3_1.setForeground(Color.BLACK);
		label3_1.setFont(new Font("Dialog", Font.BOLD, 18));
		label3_1.setBounds(497, 253, 98, 29);
		contentPane.add(label3_1);
		
		
		contentPane.add(t10);
		
		
		contentPane.add(t11);
		
		
		contentPane.add(t12);
		
		JLabel lblVotreContrat = new JLabel("Votre contrat  :");
		lblVotreContrat.setForeground(SystemColor.textHighlight);
		lblVotreContrat.setFont(new Font("Tahoma", Font.BOLD, 20));
		lblVotreContrat.setBounds(464, 110, 187, 29);
		contentPane.add(lblVotreContrat);
		
		
		JButton btnNewButton = new JButton("Signaler un probleme au niveau du modem");
		Image img2 = new ImageIcon(this.getClass().getResource("/exclamation-mark.png")).getImage();
		btnNewButton.setIcon(new ImageIcon(img2));
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				probleme pb=new probleme(user);
				pb.setVisible(true);
				
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 13));
		btnNewButton.setForeground(Color.BLUE);
		btnNewButton.setBounds(521, 619, 349, 51);
		contentPane.add(btnNewButton);
		
		
		

		 

	}
}
