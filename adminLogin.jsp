<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Login - Panchayat Portal</title>
    <link rel="stylesheet" type="text/css" href="/css/adminLogin.css">
</head>
<body>

<header class="gov-banner">
    <div class="banner-right">
        <h2>Rural Panchayat Complaint Management Admin Portal</h2>
    </div>
</header>

<section class="form-section">
    <form action="/admin/login" method="post" class="admin-form">

        <div class="form-row">
            <label for="email">Email ID</label>
            <input type="email" id="email" name="email" required placeholder="Enter your email" />
        </div>

        <div class="form-row">
            <label for="password">Password</label>
            <input type="password" id="password" name="password" required placeholder="Enter your password" />
        </div>

        <div class="form-row forgot-link">
            <a href="/admin/forgot-password">Forgot Password?</a>
        </div>

        <div class="form-row">
            <button type="submit">Admin Login</button>
        </div>
    </form>
       <c:if test="${not empty errorMessage}">
            <div class="error-msg">${errorMessage}</div>
        </c:if>

        <c:if test="${not empty successMessage}">
            <div class="success-msg">${successMessage}</div>
        </c:if>
</section>

</body>
</html>
