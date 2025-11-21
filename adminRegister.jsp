<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Admin Registration - Panchayat Portal</title>
    <link rel="stylesheet" type="text/css" href="/css/adminRegister.css">
</head>
<body>

<header class="gov-banner">
   <!--   <div class="banner-left">
        <img src="/img/emblem.png" alt="National Emblem" />
    </div>
    -->
    <div class="banner-right">
       
        <h2>Rural Panchayat Complaint Management Admin Portal</h2>
      <!--   <h3>Admin Registration</h3> -->
    </div>
</header>

<section class="form-section">
    <form action="/admin/register" method="post" class="admin-form">
        <div class="form-row">
            <label for="name">Full Name</label>
            <input type="text" id="name" name="name" required />
        </div>

        <div class="form-row">
            <label for="email">Email ID</label>
            <input type="email" id="email" name="email" required />
        </div>

        <div class="form-row">
            <label for="password">Password</label>
            <input type="password" id="password" name="password" required />
        </div>

        <div class="form-row">
            <label for="mobile">Mobile No.</label>
            <input type="text" id="mobile" name="mobile" required />
        </div>

        <div class="form-row">
            <label for="panchyetId">Select Panchyet:</label>
<select name="panchyetId" required>
    <option value="">-- Select Panchyet --</option>
    <c:forEach var="p" items="${panchayats}">
        <option value="${p.id}">${p.name}</option>
    </c:forEach>
</select>
        </div>

        <div class="form-row">
            <button type="submit">Register Admin</button>
        </div>
    </form>
</section>

</body>
</html>