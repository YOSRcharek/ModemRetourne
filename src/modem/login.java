package modem;

import java.awt.EventQueue;
import java.sql.Connection;

import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;


import java.awt.Color;


import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import java.awt.Font;
import java.awt.Image;
import java.awt.SystemColor;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;

public class login {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					login window = new login();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
Connection cnx=null;
private JTextField textField;
private JPasswordField passwordField;
	/**
	 * Create the application.
	 */
	public login() {
		initialize();
		cnx=connexion.dbConnect();
		
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.getContentPane().setBackground(SystemColor.activeCaption);
		frame.setAutoRequestFocus(false);
		frame.setAlwaysOnTop(true);
		frame.setBounds(100, 100, 730, 453);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JLabel l1 = new JLabel("Username :");
		l1.setForeground(Color.BLUE);
		l1.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 32));
		l1.setBounds(247, 151, 163, 45);
		frame.getContentPane().add(l1);
		
		JLabel lblNewLabel_1 = new JLabel("Password :");
		lblNewLabel_1.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 32));
		lblNewLabel_1.setForeground(Color.BLUE);
		lblNewLabel_1.setBackground(Color.WHITE);
		lblNewLabel_1.setBounds(247, 225, 149, 45);
		frame.getContentPane().add(lblNewLabel_1);
		
		textField = new JTextField();
		textField.setFont(new Font("Tahoma", Font.PLAIN, 25));
		textField.setForeground(Color.BLUE);
		textField.setBounds(414, 151, 222, 45);
		frame.getContentPane().add(textField);
		textField.setColumns(10);
		
		passwordField = new JPasswordField();
		passwordField.setFont(new Font("Tahoma", Font.PLAIN, 25));
		passwordField.setForeground(Color.BLUE);
		passwordField.setBounds(414, 225, 222, 45);
		frame.getContentPane().add(passwordField);
		
		JButton btnNewButton = new JButton("Connect");
		btnNewButton.setForeground(Color.BLUE);
		btnNewButton.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 22));
		btnNewButton.setBackground(Color.LIGHT_GRAY);
		JComboBox comboBox = new JComboBox();
		comboBox.setToolTipText("");
		comboBox.setFont(new Font("Times New Roman", Font.BOLD, 25));
		comboBox.setForeground(Color.BLUE);
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"client", "commercial", "technicien"}));
		comboBox.setBounds(414, 68, 222, 45);
		frame.getContentPane().add(comboBox);
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					String user2=comboBox.getSelectedItem().toString();
            	    String user=textField .getText();
            	    String pass=passwordField.getText();
            		Statement state = cnx.createStatement();
            	    ResultSet res=state.executeQuery("select * from log where login='"+user+"'and pass='"+pass+"'and user='"+user2+"'");
            	    int count=0;
            	    while(res.next()) {
            	    	String id=res.getString("idtechnicien");
            	    	String id1=res.getString("idclient");
            	    	String id2=res.getString("idcommercial");
            	    count++;
		            if (count==1) {
		            	JOptionPane.showMessageDialog(null,"Username and Password is correct");
		            	frame.dispose();
		            	if (comboBox.getSelectedItem().equals("technicien")) {
		            		technique tech  = new technique (id);
			            	tech.setVisible(true);
		            	}
		            	if (comboBox.getSelectedItem().equals("commercial")) {
		            		commercial com1 =new commercial(id2);
			            	com1.setVisible(true);
		            	}
		            	if (comboBox.getSelectedItem().equals("client")) {
		                       client c = new client(id1);
		                        c.setVisible(true);
		            	}
		            }else if(count>1) {
		            	JOptionPane.showMessageDialog(null,"Duplicate Username and password");
		            }else {
		            	JOptionPane.showMessageDialog(null,"Username and Password is not correct Try Again...");
		            }}
            	}catch(Exception exc) {
            		JOptionPane.showMessageDialog(null,exc);
            	}}
		     });
		Image img2 = new ImageIcon(this.getClass().getResource("/check.png")).getImage();
		btnNewButton.setIcon(new ImageIcon(img2));
		btnNewButton.setBounds(287, 319, 149, 51);
		frame.getContentPane().add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Reset");
		btnNewButton_1.setForeground(Color.BLUE);
		btnNewButton_1.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 22));
		btnNewButton_1.setBackground(Color.LIGHT_GRAY);
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				passwordField.setText(" ");
    	    	textField.setText(" ");
			}
		});
		btnNewButton_1.setBounds(503, 319, 143, 51);
		frame.getContentPane().add(btnNewButton_1);
		
		
		
		JLabel lblUser = new JLabel("User :");
		lblUser.setForeground(Color.BLUE);
		lblUser.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 32));
		lblUser.setBounds(261, 68, 122, 45);
		frame.getContentPane().add(lblUser);
		
		JLabel lblNewLabel = new JLabel("");
		Image img = new ImageIcon(this.getClass().getResource("/login (2).png")).getImage();
		lblNewLabel.setIcon(new ImageIcon(img));
		lblNewLabel.setBounds(64, 10, 170, 354);
		frame.getContentPane().add(lblNewLabel);

	}
}
