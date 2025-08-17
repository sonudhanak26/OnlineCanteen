package com.canteen.servlet.cart;

import com.canteen.dao.OrderDAO;
import com.canteen.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/my-orders")
public class MyOrdersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }
        User u = (User) s.getAttribute("user");
        try {
            List<String> rows = new OrderDAO().findOrdersForUser(u.getId());
            s.setAttribute("myOrders", rows);
            resp.sendRedirect("myorders.jsp");
        } catch (SQLException e) {
            e.printStackTrace();
            resp.sendRedirect("myorders.jsp?error=db");
        }
    }
}
