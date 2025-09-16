package modem;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;
import javax.swing.JList;
import javax.swing.AbstractListModel;
import javax.swing.JSpinner;
import javax.swing.JComboBox;
import javax.swing.JScrollBar;
import javax.swing.JTextArea;
import javax.swing.ListSelectionModel;

public class Update extends JFrame {

	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Update frame = new Update();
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
	public Update() {
		Connection cnx=null;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 637, 327);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblModifierUnClient = new JLabel("Modifier les donn\u00E9es ");
		lblModifierUnClient.setForeground(Color.BLUE);
		lblModifierUnClient.setFont(new Font("Tahoma", Font.BOLD, 25));
		lblModifierUnClient.setBounds(175, 10, 286, 35);
		contentPane.add(lblModifierUnClient);
		
		JLabel lblNewLabel_1_2_1_1 = new JLabel("Veuillez selectionner la table \u00E0 modifier :");
		lblNewLabel_1_2_1_1.setFont(new Font("Dialog", Font.PLAIN, 20));
		lblNewLabel_1_2_1_1.setBounds(111, 74, 400, 24);
		contentPane.add(lblNewLabel_1_2_1_1);
		
		 String[]table={"Client", "Contrat", "Modem", "Abonnement"};
		JComboBox comboBox = new JComboBox(table);
		comboBox.setFont(new Font("Tahoma", Font.BOLD, 20));
		comboBox.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(e.getSource()==comboBox) {
					
					for(int i=0;i<4;i++) {
						if(comboBox.getSelectedIndex()==0) {
							modifierClient client=new modifierClient();
							client.setVisible(true);
					
						}		
						if(comboBox.getSelectedIndex()==1) {
							modifierContrat contrat=new modifierContrat();
							contrat.setVisible(true);
					
						}		
						if(comboBox.getSelectedIndex()==2) {
							modifierModem modem=new modifierModem();
							modem.setVisible(true);
					
						}		
						if(comboBox.getSelectedIndex()==3) {
							modifierAb abonne=new modifierAb();
							abonne.setVisible(true);
					
						}		
					
					
					
					}		}}
			
		});
		
		comboBox.setBounds(204, 123, 170, 43);
		contentPane.add(comboBox);
	
		
		
	}
}
