package Dao;

import Entity.Student;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class StudentDao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/studentdata";

    private static final String USER = "root";

    private static final String PASSWORD = "Rajababu@2004";


    public void saveStudent(Student student) {

        String sql = "INSERT INTO student " +
                "(name, registrationNumber, email, course) " +
                "VALUES (?, ?, ?, ?)";

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection connection =
                    DriverManager.getConnection(
                            URL,
                            USER,
                            PASSWORD
                    );

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(1, student.getName());
            statement.setString(2, student.getRegistrationNumber());
            statement.setString(3, student.getEmail());
            statement.setString(4, student.getCourse());

            int r = statement.executeUpdate();

            if (r > 0) {
                System.out.println("Student saved in database.");
            }
            statement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}