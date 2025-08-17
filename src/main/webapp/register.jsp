<%@ page contentType="text/html;charset=UTF-8" %>
<html><head><title>Register</title><link rel="stylesheet" href="assets/css/styles.css"></head>
<body>
<jsp:include page="includes/navbar.jspf"/>
<div class="container">
  <div class="card">
    <h3>Create Account</h3>
    <form method="post" action="register">
      <label>Name</label><br/><input type="text" name="name" required/><br/><br/>
      <label>Email</label><br/><input type="email" name="email" required/><br/><br/>
      <label>Password</label><br/><input type="password" name="password" required/><br/><br/>
      <button class="btn" type="submit">Register</button>
    </form>
    <% if ("exists".equals(request.getParameter("error"))) { %>
      <p class="alert">Email already exists.</p>
    <% } %>
  </div>
</div>
</body></html>
