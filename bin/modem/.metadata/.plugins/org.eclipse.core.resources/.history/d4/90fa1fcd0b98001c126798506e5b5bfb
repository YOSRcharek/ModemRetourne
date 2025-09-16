package modem;


import java.sql.Connection;
import java.sql.DriverManager;


import javax.swing.JOptionPane;

public class connexion {
	Connection cnx =null;
	public static Connection dbConnect() {
		
		try {
			
			Connection cnx =DriverManager.getConnection("jdbc:mysql://localhost:3306/connexion","root","yosr");
			
			return cnx;
		}catch(Exception e) {
			JOptionPane.showMessageDialog(null,e);
			return null;
		}
	}
}

