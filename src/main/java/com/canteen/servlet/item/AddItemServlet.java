package com.canteen.servlet.item;

import com.canteen.dao.ItemDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;

@WebServlet("/admin/add-item")
public class AddItemServlet extends HttpServlet {
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("user") == null || 
            !"admin".equals(((com.canteen.model.User)s.getAttribute("user")).getRole())) {
            resp.sendError(403);
            return;
        }
        String name = req.getParameter("name");
        String price = req.getParameter("price");
        String category = req.getParameter("category");
        try {
            new ItemDAO().add(name, new BigDecimal(price), category);
            resp.sendRedirect("..//admin.jsp?added=1");
        } catch (SQLException e) {
            e.printStackTrace();
            resp.sendRedirect("..//admin.jsp?error=db");
        }
    }
}
