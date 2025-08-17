package com.canteen.servlet.cart;

import com.canteen.dao.OrderDAO;
import com.canteen.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

@WebServlet("/admin/orders")
public class AdminOrdersServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("user") == null ||
                !"admin".equals(((User)s.getAttribute("user")).getRole())) {
            resp.sendError(403);
            return;
        }
        try {
            s.setAttribute("allOrders", new OrderDAO().findAllOrders());
            resp.sendRedirect("../admin_orders.jsp");
        } catch (SQLException e) {
            e.printStackTrace();
            resp.sendRedirect("../admin_orders.jsp?error=db");
        }
    }
}
