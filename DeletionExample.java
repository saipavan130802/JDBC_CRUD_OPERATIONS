package jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DeletionExample {
	
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName="root";
	static final String password="root";
	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_Url, userName,password);
				Statement statement=connection.createStatement()){
			String delQurey="DELETE FROM EMPLOYEE WHERE ENO=1";
			statement.execute(delQurey);
			System.out.println("Deleted Successfully");
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}

}
