package jdbcprograms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertTableRecords {
	
	static final String jdbc_Url="jdbc:mysql://localhost:3306/jfs_30";
	static final String userName="root";
	static final String password="root";
	public static void main(String[] args) {
		try (Connection connection=DriverManager.getConnection(jdbc_Url,userName,password);
				Statement statement=connection.createStatement()){
				
				Scanner s=new Scanner(System.in);
				System.out.println("Enter number of records to be inserted");
				int NoOfRecords=s.nextInt();
				for(int i=0;i<NoOfRecords;i++) {
			
				System.out.println("Enter Employee No");
				int ENO=s.nextInt();
				s.nextLine();
				System.out.println("Enter Employee Name");
				String ENAME=s.nextLine();
				System.out.println("Enter Employee Salary");
				int ESAL=s.nextInt();
				System.out.println("Enter Employee Address");
				String EADDR=s.next();
			
				String insertSql="insert into employee(ENO,ENAME,ESAL,EADDR)"+
				"values("+ENO+",'"+ENAME+"',"+ESAL+",'"+EADDR+"')";
				int rowsEffected=statement.executeUpdate(insertSql);
			if(rowsEffected==1) {
				System.out.println("Record "+(i+1)+ " inserted Successfully");
				if(i+1==NoOfRecords) {
					System.out.println("All Records Inserted Successfully");
				}
			}
			else {
				System.out.println("Failed to insert record");
			}
				}
		}catch(SQLException e){
			e.printStackTrace();
		}

	}

}
