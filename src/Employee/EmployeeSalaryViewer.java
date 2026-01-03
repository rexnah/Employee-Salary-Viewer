package Employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class EmployeeSalaryViewer {

	public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Employee ID: ");
		int emplid = sc.nextInt();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/dprom", "root", "root");
			String sql = "SELECT name, salary FROM employees WHERE empid =?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setInt(1, emplid);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				String name = rs.getString("name");
				double balance = rs.getDouble("salary");
				
				System.out.println("Employee Name: "+ name);
				System.out.println("Salary: $"+balance);}
			else {
				System.out.println("Employee Not Registered!");
						
			}
			con.close();
			sc.close();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}

}
