package com.canteen.servlet.cart;

import com.canteen.model.CartItem;
import com.canteen.model.Item;
import com.canteen.dao.ItemDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.*;

@WebServlet("/cart/add")
public class AddToCartServlet extends HttpServlet {
    @SuppressWarnings("unchecked")
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        int itemId = Integer.parseInt(req.getParameter("itemId"));
        String name = req.getParameter("name");
        BigDecimal price = new BigDecimal(req.getParameter("price"));
        int qty = Integer.parseInt(req.getParameter("qty"));

        HttpSession session = req.getSession(true);
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();

        boolean updated = false;
        for (CartItem ci : cart) {
            if (ci.getItemId() == itemId) {
                ci.setQuantity(ci.getQuantity() + qty);
                updated = true; break;
            }
        }
        if (!updated) cart.add(new CartItem(itemId, name, price, qty));
        session.setAttribute("cart", cart);
        resp.sendRedirect("../cart.jsp");
    }
}
