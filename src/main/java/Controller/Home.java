package Controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/home")
public class Home extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        Cookie [] cookies= req.getCookies();
        String email = null;
        if(cookies != null){
            for(Cookie cookie:cookies){
                if("email".equals(cookie.getName())) {
                    email=cookie.getValue();
                    break;
                }
            }
        }
        if (email !=null)
        {
            System.out.println("email:"+email);
        }
        else{
            System.out.println("Cookies not found");
        }
    }
}