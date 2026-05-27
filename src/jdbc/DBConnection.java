package jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
  public static Connection getConnection() {
	  Connection conn =null;
	  try {
		  String url="jdbc:mysql://localhost:3306/studentdb";
		  String username="root";
		  String password="qwertyuiop";
		  
		  conn = DriverManager.getConnection(url, username, password);
          System.out.println(" Database Connected!");
	  }
	  catch(Exception e) {
		  System.out.println(" Connection Failed: " +e.getMessage());
	  }
	  return conn;
  }
}
