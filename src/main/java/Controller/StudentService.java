
package Controller;
import Dao.StudentDao;
import Entity.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

    @WebServlet("/register")
    public class StudentService extends HttpServlet {

        private StudentDao studentDao;

        @Override
        public void init() {

            studentDao = new StudentDao();
        }


        @Override
        protected void doPost(HttpServletRequest request,
                             HttpServletResponse response)
                throws ServletException, IOException {



            String name =
                    request.getParameter("name");

            String registrationNumber =
                    request.getParameter("registrationNumber");

            String email =
                    request.getParameter("email");

            String course =
                    request.getParameter("course");

        String
                Password =request.getParameter("Password");

            Student student = new Student(
                    name,
                    registrationNumber,
                    email,
                    course,
                    Password
            );



            System.out.println("Student Details:");
            System.out.println("Name :"+name);
            System.out.println("Registration number :"+registrationNumber);
            System.out.println("Email :"+email);
            System.out.println("Course :"+course);
            System.out.println("Password: " +Password);

            studentDao.saveStudent(student);
            response.sendRedirect("login.html");
        }
    }