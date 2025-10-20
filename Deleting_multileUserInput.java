package jdbcprograms;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Deleting_multileUserInput {

			
			static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs_30";
			static final String userName="root";
			static final String password="root";
			public static void main(String[] args) {
				Scanner s=new Scanner(System.in);
				try(Connection connection=DriverManager.getConnection(jdbc_Url, userName,password);
						Statement statement=connection.createStatement()){
					System.out.println("Enter no of employees to be deleted");
					int n=s.nextInt();
					for(int i=0;i<n;i++) {
					System.out.println("Enter Employee Number to be deleted");
					int no=s.nextInt();
					String delQurey="DELETE FROM EMPLOYEE WHERE ENO="+no;
					int rowsAffected = statement.executeUpdate(delQurey);

		            if (rowsAffected > 0) {
		                System.out.println("Deleted Successfully for ENO: " + no);
		            } else {
		                System.out.println("Employee Not Found with ENO: " + no);
		            }
					}
					
				}catch(SQLException e) {
					e.printStackTrace();
				}

			}

		}


	
