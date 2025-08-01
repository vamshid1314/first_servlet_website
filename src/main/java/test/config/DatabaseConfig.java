package test.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConfig{
	public static Connection getConnection(){
		
		String dbUrl = "jdbc:mysql://localhost:3306/demo?useSSL=false";
		
		String dbUserName = "root";
		String dbPassword = "Vamshi@1309";
		Connection con = null;
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(dbUrl, dbUserName, dbPassword);
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}
		return con;
	}
}
