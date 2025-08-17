package com.canteen.servlet.cart;

import com.canteen.dao.OrderDAO;
import com.canteen.model.CartItem;
import com.canteen.model.User;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.util.*;

@WebServlet("/cart/place-order")
public class PlaceOrderServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        HttpSession s = req.getSession(false);
        if (s == null || s.getAttribute("user") == null) {
            resp.sendRedirect("../login.jsp");
            return;
        }
        User u = (User) s.getAttribute("user");
        List<CartItem> cart = (List<CartItem>) s.getAttribute("cart");
        if (cart == null || cart.isEmpty()) {
            resp.sendRedirect("../cart.jsp?empty=1");
            return;
        }
        OrderDAO dao = new OrderDAO();
        try {
            for (CartItem ci : cart) {
                dao.placeOrder(u.getId(), ci.getItemId(), ci.getQuantity());
            }
            s.removeAttribute("cart");
            resp.sendRedirect("../myorders.jsp?placed=1");
        } catch (SQLException e) {
            e.printStackTrace();
            resp.sendRedirect("../cart.jsp?error=db");
        }
    }
}
