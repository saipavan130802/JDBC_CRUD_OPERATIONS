package jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Update_singleUserInput {


	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName="root";
	static final String password="root";
	public static void main(String[] args) {
		try(Connection connection=DriverManager.getConnection(jdbc_Url, userName,password);
				Statement statement=connection.createStatement()){
			Scanner s=new Scanner(System.in);
			System.out.println("Enter Employee Number to be updated");
			int no=s.nextInt();
			String UpdateQurey="UPDATE EMPLOYEE SET ESAL=90000000 WHERE ENO="+no;
			int rowsAffected = statement.executeUpdate(UpdateQurey);

            if (rowsAffected > 0) {
                System.out.println("Updated Successfully for ENO: " + no);
            } else {
                System.out.println("Employee Not Found with ENO: " + no);
            }
			
		}catch(SQLException e) {
			e.printStackTrace();
		}

	}
}
