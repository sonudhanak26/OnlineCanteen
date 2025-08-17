package com.canteen.servlet.item;

import com.canteen.dao.ItemDAO;
import com.canteen.model.Item;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

@WebServlet("/items")
public class ListItemsServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        ItemDAO dao = new ItemDAO();
        try {
            List<Item> items = dao.findAll();
            req.getSession().setAttribute("items", items);
            resp.sendRedirect("items.jsp");
        } catch (SQLException e) {
            e.printStackTrace();
            resp.sendRedirect("index.jsp?error=db");
        }
    }
}
