<%@ page contentType="text/html;charset=UTF-8" %>
<html><head><title>Admin</title><link rel="stylesheet" href="assets/css/styles.css"></head>
<body>
<jsp:include page="includes/navbar.jspf"/>
<div class="container">
  <div class="card">
    <h3>Add Item</h3>
    <form method="post" action="admin/add-item">
      <label>Name</label><br/><input type="text" name="name" required/><br/><br/>
      <label>Price</label><br/><input type="number" step="0.01" name="price" required/><br/><br/>
      <label>Category</label><br/><input type="text" name="category" required/><br/><br/>
      <button class="btn" type="submit">Add</button>
    </form>
    <% if ("1".equals(request.getParameter("added"))) { %>
      <p class="alert">Item added.</p>
    <% } %>
  </div>
  <div class="card">
    <h3>Orders</h3>
    <a class="btn" href="admin/orders">Refresh Orders</a>
  </div>
</div>
</body></html>
