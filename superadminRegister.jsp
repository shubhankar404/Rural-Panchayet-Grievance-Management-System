<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>SuperAdmin Registration - Panchayat Portal</title>
    <link rel="stylesheet" type="text/css" href="<c:url value='/css/superadminRegister.css' />">
</head>
<body>

<div class="gov-header">
    <h2>Rural Panchayat Complaint Management SuperAdmin Portal</h2>
</div>

<section class="form-section">
    <h3>SuperAdmin Registration</h3>
    <form action="/super/admin/register" method="post" class="superadmin-form">
        <div class="form-row">
            <label for="name">Full Name</label>
            <input type="text" id="name" name="name" required />
        </div>

        <div class="form-row">
            <label for="email">Email Address</label>
            <input type="email" id="email" name="email" required />
        </div>

        <div class="form-row">
            <label for="mobile">Mobile Number</label>
            <input type="text" id="mobile" name="mobile" required />
        </div>

        <div class="form-row">
            <label for="password">Password</label>
            <input type="password" id="password" name="password" required />
        </div>

        <div class="form-row">
            <label for="blockId">Select Region</label>
            <select name="blockId" id="blockId" required>
                <option value="">-- Select Region --</option>
                <c:forEach var="sa" items="${block}">
        <option value="${sa.id}">${sa.name}</option>
    </c:forEach>
            </select>
        </div>

        <div class="form-row">
            <button type="submit">Register SuperAdmin</button>
        </div>
    </form>
</section>

</body>
</html>
