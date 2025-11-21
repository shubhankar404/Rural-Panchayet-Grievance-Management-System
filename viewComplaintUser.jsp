<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>My Filed Complaints</title>
<link rel="stylesheet" type="text/css" href="/css/viewComplaintUser.css">
</head>
<body>
<div class="complaint-table-container">
  <h2>My Filed Complaints</h2>

  <c:if test="${empty complaints}">
    <p style="color: gray;">No complaints found.</p>
  </c:if>

  <c:if test="${not empty complaints}">
    <table class="complaint-table">
      <thead>
        <tr>
          <th>Title</th>
          <th>Description</th>
          <th>Status</th>
          <th>Filed On</th>
          <th>Last Updated</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="complaint" items="${complaints}">
          <tr>
            <td>${complaint.title}</td>
            <td>${complaint.description}</td>
            <td>
              <span class="status status-${complaint.status}">
                ${complaint.status}
              </span>
            </td>
            <td>${complaint.createdAtFormatted}</td>
            <td>${complaint.updatedAtFormatted}</td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </c:if>
</div>
</body>
</html>
