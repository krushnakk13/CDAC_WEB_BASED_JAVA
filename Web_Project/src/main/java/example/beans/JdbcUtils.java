package example.beans;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcUtils {
	public static Connection obtainConnection() throws Exception {
		String URL = "jdbc:mysql://localhost:3306/cdac?useSSL=false";
		String userName = "root";
		String password = "root";
		Connection dbConnection = DriverManager.getConnection(URL, userName, password);
		return dbConnection;
	}

}
