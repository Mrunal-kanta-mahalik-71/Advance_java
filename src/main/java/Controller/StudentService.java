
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
        protected void doGet(HttpServletRequest request,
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



            Student student = new Student(
                    name,
                    registrationNumber,
                    email,
                    course
            );



            System.out.println("Student Details:");
            System.out.println("Name :"+name);
            System.out.println("Registration number :"+registrationNumber);
            System.out.println("Email :"+email);
            System.out.println("Course :"+course);



            studentDao.saveStudent(student);
        }
    }