<%@ page contentType="text/html;charset=UTF-8" %>
<html><head><title>Login</title><link rel="stylesheet" href="assets/css/styles.css"></head>
<body>
<jsp:include page="includes/navbar.jspf"/>
<div class="container">
  <div class="card">
    <h3>Login</h3>
    <form method="post" action="login">
      <label>Email</label><br/><input type="email" name="email" required/><br/><br/>
      <label>Password</label><br/><input type="password" name="password" required/><br/><br/>
      <button class="btn" type="submit">Login</button>
    </form>
    <% if ("1".equals(request.getParameter("error"))) { %>
      <p class="alert">Invalid credentials.</p>
    <% } %>
    <% if ("1".equals(request.getParameter("registered"))) { %>
      <p class="alert">Registered! Please login.</p>
    <% } %>
  </div>
</div>
</body></html>
