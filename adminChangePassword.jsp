<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>password-change</title>
<link rel="stylesheet" href="/css/adminChangePassword.css" />
</head>
<body>
<div class="change-password-container">
  <h2>Change Password</h2>

  <form action="/admin/change-password" method="post">
      <label>Old Password:</label>
      <input type="password" name="oldpassword" required />

      <label>New Password:</label>
      <input type="password" name="newpassword" required />

      <label>Confirm New Password:</label>
      <input type="password" name="confirmpassword" required />

      <button type="submit">Change Password</button>
  </form>

  <c:if test="${not empty errorMessage}">
  <div class="error-msg">${errorMessage}</div>
  
</c:if>

<c:if test="${not empty successMessage}">
  <div class="success-msg">${successMessage}</div>
  
</c:if>
</div>


</body>
</html>