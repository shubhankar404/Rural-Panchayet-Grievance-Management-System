<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
        <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Register Complaint</title>
    <link rel="stylesheet" type="text/css" href="/css/complaint.css">
</head>
<body>

<div class="container">
    <h2>Register Complaint</h2>

    <form action="/complaint/register" method="post">
        
        <label for="title">Complaint Title</label>
        <input type="text" id="title" name="title" placeholder="Enter complaint title" required />

        <label for="description">Description</label>
        <textarea id="description" name="description" rows="5" placeholder="Describe your complaint" required></textarea>

        <label for="departmentId">Select Department</label>
        <select id="departmentId" name="departmentId" required>
            <option value="">-- Select Department --</option>
            <c:forEach var="dept" items="${departments}">
                <option value="${dept.id}">${dept.name}</option>
            </c:forEach>
        </select>

        <button type="submit">Submit Complaint</button>
    </form>
    
    <c:if test="${not empty successMessage}">
  <div class="successMessage">${successMessage}</div>
</c:if>
<c:if test="${not empty errorMessage}">
  <div class="errorMessage">${errorMessage}</div>
</c:if>
</div>

</body>
</html>