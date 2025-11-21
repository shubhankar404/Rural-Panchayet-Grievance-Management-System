<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
     <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
  <head>
    <title>User Dashboard - Rural Panchayat Complaint Portal</title>
    <link rel="stylesheet" href="/css/userDashboard.css" />
  </head>
  <body>
    <div class="dashboard-container">
      <!-- Sidebar -->
      <aside class="sidebar">
        <h2>Citizen Menu</h2>
        <ul>
          <li class="active"><a href="/user/dashboard">Dashboard</a></li>
          <li><a href="/user/dashboard?section=complaint">Register Complaint</a></li>
          <li><a href="/user/dashboard?section=viewComplaintUser">View My Complaints</a></li>
          <li><a href="#">Track Complaint</a></li>
          <li><a href="#">Profile Management</a></li>
          <li><a href="/user/dashboard?section=changePassword">Change Password</a></li>
          <li><a href="/user/logout">Logout</a></li>
        </ul>
      </aside>

      <!-- Main Panel -->
     <div class="main-panel">
  <div class="top-bar">
    <span>Welcome, <b>${sessionScope.name}</b></span>
    <div class="profile-icon">&#128100;</div>
  </div>

  <c:choose>
     <c:when test="${param.section == 'changePassword'}">
         <jsp:include page="userChangePassword.jsp"/>
     </c:when>
     <c:when test="${param.section=='complaint'}">
     <jsp:include page="complaint.jsp"></jsp:include>
     </c:when>
     <c:when test="${param.section=='viewComplaintUser'}">
     <jsp:include page="viewComplaintUser.jsp"></jsp:include>
     </c:when>
     <c:otherwise>
        <div class="card-container">
          <div class="card">
            <h3>Register Complaint</h3>
            <a href="/user/dashboard?section=complaint" class="card-btn">File Now</a>
          </div>
          <div class="card">
            <h3>Track Complaint</h3>
            <a href="#" class="card-btn">Track Now</a>
          </div>
          <div class="card">
            <h3>Total Complaints</h3>
            <p class="count">${complaintcount}</p>
          </div>
        </div>
     </c:otherwise>
  </c:choose>
</div>
  </body>
</html>