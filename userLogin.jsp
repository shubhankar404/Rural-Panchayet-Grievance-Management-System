<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>userLogin</title>
<link rel="stylesheet" type="text/css" href="/css/userLogin.css">	
</head>
<body>
<div class="gov-header">
      <h2>Rural Panchayat Complaint Management System</h2>
    </div>

    <div class="login-form">
      <h3>User Login</h3>
      <form action="/user/login" method="post">
        <label for="email">Email Address:</label>
        <input type="email" id="email" name="email" required placeholder="Enter your Email"/>

        <label for="password">Password:</label>
        <input type="password" id="password" name="password" required placeholder="Enter your Password"/>

        <div class="forgot-password">
          <a href="/user/forgot-password">Forgot Password?</a>
        </div>

        <button type="submit">Login</button>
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