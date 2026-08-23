package Dao;

import Entity.Student;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.ParsePosition;


public class StudentDao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/studentdata";

    private static final String USER = "root";

    private static final String PASSWORD = "Rajababu@2004";
    private String Password;
    private String email;


    public void saveStudent(Student student) {

        String sql = "INSERT INTO student " +
                "(name, registrationNumber, email, course,Password) " +
                "VALUES (?, ?, ?, ?,? )";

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
            statement.setString(5, student.getPassword());
            int r = statement.executeUpdate();

          //  StudentDao studentDao=new StudentDao();
            if (r > 0) {
               // resp.sendRedirect("login.html");
            }
            statement.close();
            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }


    }

    public boolean login(String email,String Password){
        String sql= "select *from student where email =? and Password =?";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection=DriverManager.getConnection(URL,USER, PASSWORD);
            PreparedStatement preparedStatement=connection.prepareStatement(sql);

            preparedStatement.setString(1,email);
            preparedStatement.setString(2,Password);
                ResultSet resultSet=preparedStatement.executeQuery();

                if(resultSet.next()){
                    preparedStatement
                            .close();
                    connection.close();
                    return true;
                }
                preparedStatement.close();
                connection.close();

                return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;

        }
    }
}