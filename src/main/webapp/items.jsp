<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*,com.canteen.model.Item" %>
<html><head><title>Menu</title><link rel="stylesheet" href="assets/css/styles.css"></head>
<body>
<jsp:include page="includes/navbar.jspf"/>
<div class="container">
  <div class="card">
    <h3>Menu</h3>
    <table class="table">
      <tr><th>#</th><th>Name</th><th>Category</th><th>Price</th><th>Action</th></tr>
      <%
        List<Item> items = (List<Item>) session.getAttribute("items");
        if (items != null) {
          for (Item it : items) {
      %>
        <tr>
          <td><%= it.getId() %></td>
          <td><%= it.getName() %></td>
          <td><%= it.getCategory() %></td>
          <td>₹ <%= it.getPrice() %></td>
          <td>
            <form method="post" action="cart/add" style="display:inline;">
              <input type="hidden" name="itemId" value="<%= it.getId() %>" />
              <input type="hidden" name="name" value="<%= it.getName() %>" />
              <input type="hidden" name="price" value="<%= it.getPrice() %>" />
              <input type="number" name="qty" value="1" min="1" style="width:60px">
              <button class="btn" type="submit">Add to Cart</button>
            </form>
          </td>
        </tr>
      <% } } else { %>
        <tr><td colspan="5">No items loaded. Click "Menu" again.</td></tr>
      <% } %>
    </table>
  </div>
</div>
</body></html>
