import java.sql.*;
import java.util.Scanner;
public class Student{
	public static void main(String args[])
	{
		String DBURL="jdbc:oracle:thin:@localhost:1521:xe";
		String USER="system";
		String PASS="Pooja@1234";
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			System.out.println("Driver Loaded Successfully");
			Connection conn=DriverManager.getConnection(DBURL,USER,PASS);
			System.out.println("Connection established Successfully");
			
	            while (true) {
	            	
	            	Scanner scanner = new Scanner(System.in);
	                System.out.println("\n--- Student Info System ---");
	                System.out.println("1. Add Student");
	                System.out.println("2. Edit Student");
	                System.out.println("3. Delete Student");
	                System.out.println("4. View Students");
	                System.out.println("5. Exit");
	                System.out.print("Enter choice: ");
	                int choice = scanner.nextInt();

	                switch (choice) {
	                    case 1 -> addStudent270(conn, scanner);
	                    case 2 -> editStudent270(conn, scanner);
	                    case 3 -> deleteStudent270(conn, scanner);
	                    case 4 -> viewStudents270(conn);
	                    case 5 -> System.exit(0);
	                    default -> System.out.println("Invalid choice!");
	                }
	            }
			
			}
		catch(Exception e)
		{
			e.printStackTrace();
		}
	}
		
		static void addStudent270(Connection conn, Scanner scanner) throws SQLException {
	        System.out.print("Enter ID: ");
	        int id = scanner.nextInt();
	        scanner.nextLine(); // clear buffer
	        System.out.print("Enter Name: ");
	        String name = scanner.nextLine();
	        System.out.print("Enter Age: ");
	        int age = scanner.nextInt();
	        scanner.nextLine();
	        System.out.print("Enter Course: ");
	        String course = scanner.nextLine();

	        String sql = "INSERT INTO students VALUES (?, ?, ?, ?)";
	        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
	            pstmt.setInt(1, id);
	            pstmt.setString(2, name);
	            pstmt.setInt(3, age);
	            pstmt.setString(4, course);
	            pstmt.executeUpdate();
	            System.out.println("Student added successfully!");
	        }
	    }

	    static void editStudent270(Connection conn, Scanner scanner) throws SQLException {
	        System.out.print("Enter student ID to edit: ");
	        int id = scanner.nextInt();
	        scanner.nextLine();
	        System.out.print("Enter new Name: ");
	        String name = scanner.nextLine();
	        System.out.print("Enter new Age: ");
	        int age = scanner.nextInt();
	        scanner.nextLine();
	        System.out.print("Enter new Course: ");
	        String course = scanner.nextLine();

	        String sql = "UPDATE students SET name=?, age=?, course=? WHERE student_id=?";
	        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
	            pstmt.setString(1, name);
	            pstmt.setInt(2, age);
	            pstmt.setString(3, course);
	            pstmt.setInt(4, id);
	            int rows = pstmt.executeUpdate();
	            if (rows > 0)
	                System.out.println("Student updated successfully!");
	            else
	                System.out.println("Student not found.");
	        }
	    }

	    static void deleteStudent270(Connection conn, Scanner scanner) throws SQLException {
	        System.out.print("Enter student ID to delete: ");
	        int id = scanner.nextInt();

	        String sql = "DELETE FROM students WHERE student_id=?";
	        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
	            pstmt.setInt(1, id);
	            int rows = pstmt.executeUpdate();
	            if (rows > 0)
	                System.out.println("Student deleted successfully!");
	            else
	                System.out.println("Student not found.");
	        }
	    }

	    static void viewStudents270(Connection conn) throws SQLException {
	        String sql = "SELECT * FROM students";
	        try (Statement stmt = conn.createStatement();
	             ResultSet rs = stmt.executeQuery(sql)) {

	            System.out.println("\nID\tName\tAge\tCourse");
	            System.out.println("----------------------------------------");
	            while (rs.next()) {
	                System.out.printf("%d\t%s\t%d\t%s\n",
	                        rs.getInt("student_id"),
	                        rs.getString("name"),
	                        rs.getInt("age"),
	                        rs.getString("course"));
	            }
	        }
	}
}
		