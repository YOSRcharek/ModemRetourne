package modem;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import net.proteanit.sql.DbUtils;



import java.awt.Font;
import java.awt.Image;

import javax.swing.JTable;
import javax.swing.JScrollPane;

import java.sql.Connection;

import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import java.awt.Color;
import javax.swing.JTextField;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.SystemColor;



public class commercial extends JFrame {

	private JPanel contentPane;
	private JTable table;
	private static  String user;


	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					commercial frame = new commercial(user);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	Connection cnx=null;
	private JTable table_2;
	private JScrollPane scrollPane_2;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JTextField textField;

	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JLabel lblNewLabel_6;
	private JLabel lblNewLabel_7;
	private JLabel lblNewLabel_8;
	private JLabel lblNewLabel_9;
	private JLabel lblNewLabel_10;
	private JLabel lblNewLabel_11;
	private JLabel lblNewLabel_12;
	private JLabel lblNewLabel_13;
	private JLabel lblNewLabel_14;
	private JLabel lblNewLabel_15;
	private JButton btnNewButton;
	private JButton btnModifier;
	private JButton btnSupprimer;
	private JTable table_4;
	private JScrollPane scrollPane_1;
	
	/**
	 * Create the frame.
	 */
	public commercial(String user) {
		cnx=connexion.dbConnect();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 868, 450);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 87, 596, 57);
		contentPane.add(scrollPane);
		
		table = new JTable();
		scrollPane.setViewportView(table);
	    scrollPane_2 = new JScrollPane();
	    scrollPane_2.setBounds(10, 296, 596, 57);
	    contentPane.add(scrollPane_2);
	    
	    JLabel text = new JLabel("New label");
    	  text.setForeground(SystemColor.desktop);
    	  text.setFont(new Font("Tahoma", Font.BOLD, 20));
    	  text.setBounds(691, 12, 163, 26);
    	
    	
	    
	    try {
	    	Statement state = cnx.createStatement();
     		
     	    ResultSet res7=state.executeQuery("select * from commercial where idcommercial='"+user+"'");
     	   while(res7.next()) {
    	    	
    	    	
    	    	text.setText(res7.getString("prenom")+" "+res7.getString("nom"));
    			
    	        }
	    
	    
	    }catch(Exception exc) {
    		exc.printStackTrace();
    	}
	    contentPane.add(text);
	    
	  
	    try {
	    	Statement state = cnx.createStatement();
	    ResultSet res=state.executeQuery("select * from client ");
	    table.setModel(DbUtils.resultSetToTableModel(res));
	    
	    
	    
	    }catch(Exception exc) {
    		exc.printStackTrace();
    	}
	    
	    
	    scrollPane_1 = new JScrollPane();
    	  scrollPane_1.setBounds(10, 192, 596, 64);
    	  contentPane.add(scrollPane_1);
    	  
    	  table_4 = new JTable();
    	  scrollPane_1.setViewportView(table_4);
    	  try {
          	
      	    Statement state2= cnx.createStatement();
      	    ResultSet res1=state2.executeQuery("SELECT * FROM CONTRAT ");
      	    table_4.setModel(DbUtils.resultSetToTableModel(res1));
      	    
    
      	}catch(Exception exc) {
      		exc.printStackTrace();
      	}
	    
	    
	    
	    
	    
	    table_2 = new JTable();
	    scrollPane_2.setViewportView(table_2);
	 
               try {
            	
            	    Statement state3= cnx.createStatement();
            	    ResultSet res2=state3.executeQuery("select * from abonnement ");
            	    table_2.setModel(DbUtils.resultSetToTableModel(res2));
            	    
            	    
          
            	}catch(Exception exc) {
            		exc.printStackTrace();
            	}
               lblNewLabel = new JLabel("Gestion des clients");
       	    lblNewLabel.setForeground(Color.BLUE);
       	    lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 26));
       	    lblNewLabel.setBounds(256, 0, 297, 47);
       	    contentPane.add(lblNewLabel);
       	    
       	    lblNewLabel_1 = new JLabel("Clients :");
       	    lblNewLabel_1.setForeground(Color.BLUE);
       	    lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD, 20));
       	    lblNewLabel_1.setBounds(10, 45, 105, 32);
       	    contentPane.add(lblNewLabel_1);
       	    
       	    lblNewLabel_2 = new JLabel("Contrats :");
       	    lblNewLabel_2.setForeground(Color.BLUE);
       	    lblNewLabel_2.setFont(new Font("Tahoma", Font.BOLD, 20));
       	    lblNewLabel_2.setBounds(10, 154, 105, 32);
       	    contentPane.add(lblNewLabel_2);
       	    
       	    lblNewLabel_3 = new JLabel("Abonnements :");
       	    lblNewLabel_3.setForeground(Color.BLUE);
       	    lblNewLabel_3.setFont(new Font("Tahoma", Font.BOLD, 20));
       	    lblNewLabel_3.setBounds(10, 254, 172, 32);
       	    contentPane.add(lblNewLabel_3);
       	    
       	    textField = new JTextField();
       	   
       	    textField.setBounds(728, 48, 126, 27);
       	    contentPane.add(textField);
       	    textField.setColumns(10);
       	     lblNewLabel_4 = new JLabel();
       	
       	     lblNewLabel_4.setFont(new Font("Tahoma", Font.BOLD, 10));
      	                   lblNewLabel_4.setBounds(736, 112, 108, 32);
      	   lblNewLabel_5 = new JLabel();
      	 
      	   lblNewLabel_5.setFont(new Font("Tahoma", Font.BOLD, 10));
      	   lblNewLabel_5.setBounds(628, 118, 105, 26);        
      	 lblNewLabel_6 = new JLabel();
      	 lblNewLabel_6.setFont(new Font("Tahoma", Font.BOLD, 10));
      	
     	  lblNewLabel_6.setBounds(628, 161, 105, 27);
     	  lblNewLabel_7 = new JLabel();
     	  lblNewLabel_7.setFont(new Font("Tahoma", Font.BOLD, 10));
     	  lblNewLabel_7.setBounds(736, 154, 118, 27);
     	  lblNewLabel_8 = new JLabel();
     	  lblNewLabel_8.setFont(new Font("Tahoma", Font.BOLD, 10));
     	  lblNewLabel_8.setBounds(628, 198, 105, 29);
     	  lblNewLabel_9 = new JLabel();
     	  lblNewLabel_9.setBounds(736, 201, 118, 26);
     	  lblNewLabel_10 = new JLabel();
     	  lblNewLabel_10.setFont(new Font("Tahoma", Font.BOLD, 10));
     	  lblNewLabel_10.setBounds(628, 254, 105, 27);
     	  lblNewLabel_11 = new JLabel();
     	  lblNewLabel_11.setBounds(736, 254, 108, 27);
     	  lblNewLabel_12 = new JLabel();
     	  lblNewLabel_12.setFont(new Font("Tahoma", Font.BOLD, 10));
     	  lblNewLabel_12.setBounds(628, 306, 85, 27);
     	  lblNewLabel_13 = new JLabel();
     	  lblNewLabel_13.setBounds(717, 306, 137, 27);

      	  lblNewLabel_14 = new JLabel();
      	  lblNewLabel_14.setBounds(628, 81, 179, 38);
      	btnNewButton = new JButton("Ajouter");
       Image img2 = new ImageIcon(this.getClass().getResource("/ajouter-un-utilisateur.png")).getImage();
      	btnNewButton.setIcon(new ImageIcon(img2));
    	  btnNewButton.addActionListener(new ActionListener() {
    	  	public void actionPerformed(ActionEvent e) {
    	     
    	  	ajouterModem modem =new ajouterModem();
        	modem.setVisible(true);
    	  		
      	
    	  	}
    	  });
    	  btnNewButton.setForeground(Color.BLUE);
    	  btnNewButton.setFont(new Font("Tahoma", Font.BOLD, 12));
    	  btnNewButton.setBounds(461, 371, 114, 32);
    	  contentPane.add(btnNewButton);
    	  
    	  btnModifier = new JButton("Modifier");
    	  Image img3 = new ImageIcon(this.getClass().getResource("/updated.png")).getImage();
        	btnModifier.setIcon(new ImageIcon(img3));

    	  btnModifier.addActionListener(new ActionListener() {
    	  	public void actionPerformed(ActionEvent e) {
    	  		Update up=new Update();
    	  		up.setVisible(true);
    	 
    	  	}
    	  });
    	  btnModifier.setForeground(Color.BLUE);
    	  btnModifier.setFont(new Font("Tahoma", Font.BOLD, 12));
    	  btnModifier.setBounds(585, 371, 114, 32);
    	  contentPane.add(btnModifier);
    	  
    	  btnSupprimer = new JButton("Supprimer");
    	  Image img4 = new ImageIcon(this.getClass().getResource("/dechets.png")).getImage();
        	btnSupprimer.setIcon(new ImageIcon(img4));

    	  btnSupprimer.addActionListener(new ActionListener() {
    	  	public void actionPerformed(ActionEvent e) {
    	  		delete d1= new delete();
    	  		d1.setVisible(true);
    	  	}
    	  });
    	  btnSupprimer.setForeground(Color.BLUE);
    	  btnSupprimer.setFont(new Font("Tahoma", Font.BOLD, 12));
    	  btnSupprimer.setBounds(709, 371, 135, 32);
    	  contentPane.add(btnSupprimer);


      	 
      	 textField.addKeyListener(new KeyAdapter() {
    	    	@Override
    	    	public void keyReleased(KeyEvent e) {
    	    		try {
    	    			String id= textField.getText();
    	    		Statement state = cnx.createStatement();
         	    ResultSet res4=state.executeQuery("select * from client where idClient="+id+"");
         	    table.setModel(DbUtils.resultSetToTableModel(res4));
         	    
         	    ResultSet res5=state.executeQuery("select * from abonnement where idClient="+id+"");
         	    table_2.setModel(DbUtils.resultSetToTableModel(res5));
         	    
         	    ResultSet res6=state.executeQuery("select * from contrat c, abonnement a where c.idContrat=a.idContrat and idClient="+id+"");
         	    table_4.setModel(DbUtils.resultSetToTableModel(res6));
         	    
         	  
       	    ResultSet res=state.executeQuery("select * from modem m , client c where c.idmodem=m.idmodem and idClient="+id+"");
       	    
       	    
       	    while(res.next()) {
       		   lblNewLabel_4.setText(res.getString("idmodem"));
       		   lblNewLabel_5.setText("IdModem");
       	      	
       		   lblNewLabel_7.setText(res.getString("reference"));
       		   lblNewLabel_6.setText("Reference");
       		   
       		   lblNewLabel_9.setText(res.getString("vitesse"));
       		   lblNewLabel_8.setText("Vitesse");
       		   
       		   lblNewLabel_11.setText(res.getString("type"));
       		   lblNewLabel_10.setText("Type");
       		   
       		   lblNewLabel_13.setText(res.getString("modele"));
       		   lblNewLabel_12.setText("Modele");
       		   
         	    
         	    
         	    
    	    		}}catch(Exception exc) {
    	    			exc.printStackTrace();
    	    		}
    	    		
    	    	}
    	    });
      	  contentPane.add(lblNewLabel_4);
      	  
      	 
      	  contentPane.add(lblNewLabel_5);
      	  
      	  
      	contentPane.add(lblNewLabel_6);
      	     contentPane.add(lblNewLabel_7);
      	  contentPane.add(lblNewLabel_8);
      	   contentPane.add(lblNewLabel_9);
      	  contentPane.add(lblNewLabel_10);
      	   contentPane.add(lblNewLabel_11);
      	  contentPane.add(lblNewLabel_12);
      	  contentPane.add(lblNewLabel_13);
      	  
      	  contentPane.add(lblNewLabel_14);
      	  
      	        	  JPanel panel = new JPanel();
      	        	  panel.setBackground(Color.WHITE);
      	        	  panel.setBounds(616, 88, 238, 265);
      	        	  contentPane.add(panel);
      	        	  
      	        	  lblNewLabel_15 = new JLabel("Recherche Par idClient :");
      	        	  lblNewLabel_15.setForeground(Color.BLUE);
      	        	  lblNewLabel_15.setFont(new Font("Tahoma", Font.BOLD, 13));
      	        	  lblNewLabel_15.setBounds(560, 57, 158, 20);
      	        	  contentPane.add(lblNewLabel_15);
      	        	  
      	        	
      	        	  
      	        	  JLabel lblNewLabel_16 = new JLabel("");
      	        	  lblNewLabel_16.setForeground(Color.ORANGE);
      	             	Image img = new ImageIcon(this.getClass().getResource("/login (4).png")).getImage();
      	  		      lblNewLabel_16.setIcon(new ImageIcon(img));
      	        	  lblNewLabel_16.setFont(new Font("Tahoma", Font.BOLD, 20));
      	        	  lblNewLabel_16.setBounds(628, 0, 64, 47);
      	        	  contentPane.add(lblNewLabel_16);
      	        	  

		
	}
}
