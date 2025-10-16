import java.util.List;

public class RunApplication {
    public static void main(String[] args) {
        connection = studentService.getConnection();

//		if (connection != null) { 
//			// Save a new student
//			save(16, "Mai", 21, "Computer Science");
//
//			// Find and print the student by ID
//			Student student = studentService.findById(1, connection);
//			if (student != null) {
//				System.out.println("Found Student: " + student.getName());
//			} else {
//				System.out.println("Student not Overlap.");
//				System.out.println("Student not found");
//			}
//		}
//	}
//	
//			// Update the student's information
//		 if (connection != null) {
//	            // Assuming the student with ID 1 already exists in the database
//	            Student student = new Student();
//	            student.setId(7);
//	            student.setName("Jam");
//	            student.setAge(21);
//	            student.setMajor("Mathematics");
//
//	            // Update the student's information
//	            studentService.updateStudent(student, connection);
//
//	            // Find and print the updated student by ID to verify the update
//	            Student updatedStudent = studentService.findById(1, connection);
//	            if (updatedStudent != null) {
//	                System.out.println("Updated Student: " + updatedStudent.getName());
//	            } else {
//	                System.out.println("Student not found");
//	            }
//	        } else {
//	            System.out.println("Failed to establish connection");
//	        }
//		 }
		// Delete the student

//		if (connection != null) {
//			// Assuming the student with ID 1 exists in the database
//			int studentIdToDelete = 8;
//
//			// Delete the student's record
//			studentService.deleteStudent(studentIdToDelete, connection);
//
//			// Verify if the student is deleted
//			if (studentService.findById(studentIdToDelete, connection) == null) {
//				System.out.println("Student with ID " + studentIdToDelete + " has been successfully deleted.");
//			} else {
//				System.out.println("Student with ID " + studentIdToDelete + " still exists.");
//			}
//		} else {
//			System.out.println("Failed to establish connection");
//		}
//	}
		if (connection != null) {
			// Retrieve and print all students
			List<Student> students = Student_Service.findAll(connection);
			for (Student student : students) {
				System.out.println(student);
			}
		} else {
			System.out.println("Failed to establish connection");
		}
	}

	private static void save(int id, String name, int age, String major) {
		Student student = new Student(id, name, age, major);
		Student_Service.insertStudent(student, connection);
	}
    }


