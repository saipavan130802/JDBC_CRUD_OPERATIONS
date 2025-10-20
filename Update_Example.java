package jdbcprograms;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class Update_Example {
		
		static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs_30";
		static final String userName="root";
		static final String password="root";
		public static void main(String[] args) {
			try(Connection connection=DriverManager.getConnection(jdbc_Url, userName,password);
					Statement statement=connection.createStatement()){
				String UpdateQurey="UPDATE EMPLOYEE SET ESAL=90000000 WHERE ENO=108";
				statement.execute(UpdateQurey);
				System.out.println("Updated Successfully");
				
			}catch(SQLException e) {
				e.printStackTrace();
			}

		}

	}
