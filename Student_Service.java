import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class Student_Service {
    // Connect database
	public Connection getConnection() {
		try {
			Class.forName("org.postgresql.Driver");
			String url = "jdbc:postgresql://localhost/school_management";
			String user = "Mai";
			String psw = "030104";
			Connection connection = DriverManager.getConnection(url, user, psw);
			return connection;
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	// get one student by id
	public Student findById(int id, Connection connection) {
		String sql = "SELECT * FROM students WHERE id = ?";
		try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
			preparedStatement.setInt(1, id);
			ResultSet resultSet = preparedStatement.executeQuery();
			if (resultSet.next()) {
				Student student = new Student();
				student.setId(resultSet.getInt("id"));
				student.setName(resultSet.getString("name"));
				student.setAge(resultSet.getInt("age"));
				student.setMajor(resultSet.getString("major"));
				return student;
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return null;
	}

	public void insertStudent(Student student, Connection connection) {
		String sql = "INSERT INTO students(name, age, major) VALUES(?, ?, ?)";
		try {
			PreparedStatement preparedStatement = connection.prepareStatement(sql);
			preparedStatement.setString(1, student.getName());
			preparedStatement.setInt(2, student.getAge());
			preparedStatement.setString(3, student.getMajor());
			preparedStatement.executeUpdate();
			System.out.println("Insert Successfully");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public void updateStudent(Student student, Connection connection) {
		int idToFind = student.getId();
		Student studentFind = findById(idToFind, connection);
		if (studentFind != null) {
			String sql = "UPDATE students SET name=?, age=?, major=? WHERE id=?";
			try {
				PreparedStatement preparedStatement = connection.prepareStatement(sql);
				preparedStatement.setString(1, student.getName());
				preparedStatement.setInt(2, student.getAge());
				preparedStatement.setString(3, student.getMajor());
				preparedStatement.setInt(4, idToFind); // Correct index for id
				preparedStatement.executeUpdate();
				System.out.println("Update Successfully");
			} catch (SQLException e) {
				e.printStackTrace();
			}
		} else {
			System.out.println("Student not found with id " + idToFind);
		}
	}

	public void deleteStudent(int idToDelete, Connection connection) {
        Student studentFind = findById(idToDelete, connection);
        if (studentFind != null) {
            String sql = "DELETE FROM students WHERE id=?";
            try {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setInt(1, idToDelete);
                preparedStatement.executeUpdate();
                System.out.println("Delete Successfully");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        } else {
            System.out.println("Student not found with id " + idToDelete);
        }
	}

	// find all students
	public List<Student> findAll(Connection connection) {
		List<Student> students = new ArrayList<>();
		String sql = "SELECT * FROM students";
		try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
			ResultSet resultSet = preparedStatement.executeQuery();
			while (resultSet.next()) {
				Student student = new Student();
				student.setId(resultSet.getInt("id"));
				student.setName(resultSet.getString("name"));
				student.setAge(resultSet.getInt("age"));
				student.setMajor(resultSet.getString("major"));
				students.add(student);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return students;
	}

}
