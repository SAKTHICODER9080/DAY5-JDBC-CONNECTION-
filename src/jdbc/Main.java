package jdbc;

public class Main {
	
	public static void main(String[] args) {
		StudentsDAO dao = new StudentsDAO();
		System.out.println("===== JDBC Student System =====\n");
		
		// Add students
		System.out.println("--- Adding Students ---");
		dao.addStudents("Sakthi", "IT", 95);
		dao.addStudents("Kumar", "HR", 88);
		dao.addStudents("Lathika", "IT", 72);
		dao.addStudents("PRIYA", "Finance", 90);
		
		
		// View all students
		System.out.println("\\n--- Viewing Students ---");
		dao.viewAllStudents();
		
		// Update marks
		System.out.println("\\n--- Updating Marks ---");
		dao.updateMarks(1, 98);
		
        // View after update
          dao.viewAllStudents();
          
          // Delete student
          System.out.println("\n--- Deleting Student ---");
          dao.deleteStudent(2);
          
       // View after delete
          dao.viewAllStudents();
	}

}
