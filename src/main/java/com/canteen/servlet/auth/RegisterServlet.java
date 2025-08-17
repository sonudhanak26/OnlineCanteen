package com.canteen.servlet.auth;

import com.canteen.dao.UserDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String role = "customer";

        UserDAO dao = new UserDAO();
        try {
            if (dao.emailExists(email)) {
                resp.sendRedirect("register.jsp?error=exists");
                return;
            }
            dao.register(name, email, password, role);
            resp.sendRedirect("login.jsp?registered=1");
        } catch (SQLException e) {
            e.printStackTrace();
            resp.sendRedirect("register.jsp?error=db");
        }
    }
}
