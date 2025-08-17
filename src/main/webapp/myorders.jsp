<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.*" %>
<html><head><title>My Orders</title><link rel="stylesheet" href="assets/css/styles.css"></head>
<body>
<jsp:include page="includes/navbar.jspf"/>
<div class="container">
  <div class="card">
    <h3>My Orders</h3>
    <ul>
      <%
        List<String> rows = (List<String>) session.getAttribute("myOrders");
        if (rows != null) for (String r : rows) {
      %>
        <li class="badge"><%= r %></li>
      <% } %>
    </ul>
    <p><a class="btn secondary" href="items">Order More</a></p>
  </div>
</div>
</body></html>
