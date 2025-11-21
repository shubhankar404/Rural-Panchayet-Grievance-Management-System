<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="ISO-8859-1">
    <title>User Register</title>
    <link rel="stylesheet" href="/css/userRegister.css">
</head>
<body>


<div class="gov-header">
    <h2>Rural Panchayat Complaint Management System</h2>
</div>

<div class="registration-form">
    <h3>User Registration</h3>

    <!-- LOCATION CASCADING FORM -->
    <form method="get" action="/user/register">
    <!-- Hidden fields to retain already entered data -->
    <input type="hidden" name="name" value="${userDto.name}" />
    <input type="hidden" name="email" value="${userDto.email}" />
    <input type="hidden" name="mobile" value="${userDto.mobile}" />
    <input type="hidden" name="address" value="${userDto.address}" />
    <input type="hidden" name="villageId" value="${userDto.villageId}" />

    <div class="form-row">
        <div class="form-group">
            <label for="district">District:</label>
            <select name="districtId" onchange="this.form.submit()">
                <option value="">-- Select District --</option>
                <c:forEach var="d" items="${districts}">
                    <option value="${d.id}" ${selectedDistrictId == d.id ? 'selected' : ''}>${d.name}</option>
                </c:forEach>
            </select>
        </div>

        <div class="form-group">
            <label for="block">Block:</label>
            <select name="blockId" onchange="this.form.submit()">
                <option value="">-- Select Block --</option>
                <c:forEach var="b" items="${blocks}">
                    <option value="${b.id}" ${selectedBlockId == b.id ? 'selected' : ''}>${b.name}</option>
                </c:forEach>
            </select>
        </div>

        <div class="form-group">
            <label for="panchyet">Panchyet:</label>
            <select name="panchyetId" onchange="this.form.submit()">
                <option value="">-- Select Panchyet --</option>
                <c:forEach var="p" items="${panchyets}">
                    <option value="${p.id}" ${selectedPanchyetId == p.id ? 'selected' : ''}>${p.name}</option>
                </c:forEach>
            </select>
        </div>

        
    </div>
</form>

<!-- MAIN REGISTRATION FORM -->
<form method="post" action="/user/register">
    <input type="hidden" name="districtId" value="${selectedDistrictId}" />
    <input type="hidden" name="blockId" value="${selectedBlockId}" />
    <input type="hidden" name="panchyetId" value="${selectedPanchyetId}" />

    <div class="form-row">
        <div class="form-group">
            <label for="name">Full Name:</label>
            <input type="text" id="name" name="name" required placeholder="Enter Your Name" value="${userDto.name}" />
        </div>

        <div class="form-group">
            <label for="email">Email Address:</label>
            <input type="email" id="email" name="email" required placeholder="Enter Your Email" value="${userDto.email}" />
        </div>
    </div>

    <div class="form-row">
        <div class="form-group">
            <label for="password">Password:</label>
            <input type="password" id="password" name="password" required placeholder="Enter Password" />
        </div>

        <div class="form-group">
            <label for="mobile">Mobile Number:</label>
            <input type="text" id="mobile" name="mobile" required placeholder="Enter Mobile" value="${userDto.mobile}" />
        </div>
    </div>

    <div class="form-row">
        <div class="form-group">
            <label for="village">Village:</label>
            <select name="villageId" required>
                <option value="">-- Select Village --</option>
                <c:forEach var="v" items="${villages}">
                    <option value="${v.id}" ${userDto.villageId == v.id ? 'selected' : ''}>${v.name}</option>
                </c:forEach>
            </select>
        </div>
    </div>

    <button type="submit">Register</button>

    <div class="login-tag">
        <span>Already have account?</span>&nbsp;<a href="/user/login">Login</a>
    </div>

    <c:if test="${not empty errorMessage}">
        <div class="error-msg">${errorMessage}</div>
    </c:if>
</form>
</div>



</body>
</html>
