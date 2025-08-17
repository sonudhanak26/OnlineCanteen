<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,java.math.BigDecimal,com.canteen.model.CartItem" %>
<html><head><title>Cart</title><link rel="stylesheet" href="../assets/css/styles.css"></head>
<body>
<jsp:include page="includes/navbar.jspf"/>
<div class="container">
  <div class="card">
    <h3>Your Cart</h3>
    <table class="table">
      <tr><th>Name</th><th>Qty</th><th>Price</th><th>Total</th></tr>
      <%
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        BigDecimal gtotal = new BigDecimal("0");
        if (cart != null) {
          for (CartItem ci : cart) {
            gtotal = gtotal.add(ci.getTotal());
      %>
        <tr>
          <td><%= ci.getName() %></td>
          <td><%= ci.getQuantity() %></td>
          <td>₹ <%= ci.getPrice() %></td>
          <td>₹ <%= ci.getTotal() %></td>
        </tr>
      <% } } %>
      <tr><th colspan="3" style="text-align:right;">Grand Total</th><th>₹ <%= gtotal %></th></tr>
    </table>
    <br/>
    <form method="post" action="place-order">
      <button class="btn" type="submit">Place Order</button>
    </form>
    <% if ("1".equals(request.getParameter("empty"))) { %>
      <p class="alert">Cart is empty.</p>
    <% } %>
  </div>
</div>
</body></html>
