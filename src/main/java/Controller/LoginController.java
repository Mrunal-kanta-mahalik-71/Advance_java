package Controller;

import Dao.StudentDao;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/login")
public class LoginController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String email =req.getParameter("email");
        String Password=req.getParameter("password");
        StudentDao studentDao=new StudentDao();

        if (studentDao.login(email,Password)){
            resp.getWriter().println("Login Successful");
            Cookie cookies= new Cookie("email",email);
            cookies.setMaxAge(60*60);
            resp.addCookie(cookies);
            resp.sendRedirect("home");
        }
        else {
            resp.getWriter()
                    .println("invalid");
        }

    }
}


