package jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentsDAO {
	// INSERT — Add student
	public void addStudents(String name,String department,double marks) {
		try {
			Connection conn = DBConnection.getConnection();
			String sql="INSERT INTO students(name,department,marks) VALUES (?,?,?)";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, name);
			ps.setString(2, department);
			ps.setDouble(3, marks);
			ps.executeUpdate();
			System.out.println("Student added : "+name);
		}
		catch(Exception e ) {
			System.out.println(" Error: " +e.getMessage());
		}
			
	}
	// SELECT — View all students
	public void viewAllStudents() {
		try {
			Connection conn = DBConnection.getConnection();
			String sql="SELECT * FROM students";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs=ps.executeQuery();
			
			System.out.println("ALL STUDENTS");
			System.out.println("ID | Name | Department | Marks");
			System.out.println("--------------------------------");
			
			while(rs.next()) {
		  System.out.println(rs.getInt("id")+" | "
			+rs.getString("name")+"|"+
			rs.getString("department")+" | "
			+rs.getDouble("marks"));
			}
		}
		catch(Exception e) {
			System.out.println(" Error: " + e.getMessage());
			
		}
		
	}
	// UPDATE — Update student marks
	public void updateMarks(int id,double newmarks) {
		try {
			Connection conn = DBConnection.getConnection();
			String sql="UPDATE students SET marks = ? WHERE id = ?";
			PreparedStatement ps=conn.prepareStatement(sql);
			ps.setDouble(1, newmarks);
			ps.setDouble(2,id);
			ps.executeUpdate();
			System.out.println(" Marks updated for ID: " +id);
		}
		catch(Exception e) {
			System.out.println(" Error: " + e.getMessage());
		}
	}
	
	// DELETE — Delete student
	public void deleteStudent(int id) {
		try {
			Connection conn =DBConnection.getConnection();
			String sql="DELETE FROM students WHERE id = ?";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, id);
			ps.executeUpdate();
			System.out.println("Student deleted with ID: "+ id );
			
		}
		catch(Exception e) {
			System.out.println(" Error: "+e.getMessage());
		}
	}
	
}




