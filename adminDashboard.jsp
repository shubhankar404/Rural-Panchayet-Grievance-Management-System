<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
  <head>
    <title>Admin Dashboard - Panchayat Office</title>
    <link rel="stylesheet" href="/css/adminDashboard.css" />
  </head>
  <body>
    <!-- Topbar -->
    <div class="topbar">
      <h1>Panchayat Complaint Dashboard</h1>
      <div class="top-links">
        <a href="viewComplaints">View Complaints</a>
        <a href="/admin/dashboard">Dashboard</a>
        <a href="forwardToBlock">Forward to Block</a>
        <a href="profile">My Profile</a>
        <!-- ✅ Pass query param to toggle content -->
        <a href="/admin/dashboard?section=changePassword">Change Password</a>
        <a href="/admin/logout">Logout</a>
      </div>
    </div>

    <!-- ✅ Department Filter Bar -->
    <form action="filterByDepartment" method="get">
      <div class="department-filter-bar">
        <label for="department">Filter by Department:</label>
        <select name="departmentId" id="department">
          <c:forEach var="dept" items="${departmentList}">
            <option value="${dept.id}">${dept.name}</option>
          </c:forEach>
        </select>
        <button type="submit">Check</button>

        <c:if test="${not empty selectedDepartmentName}">
          <span style="margin-left: 15px">
            Total complaints in <strong>${selectedDepartmentName}</strong>:
            <strong>${departmentComplaintCount}</strong>
          </span>
        </c:if>
      </div>
    </form>

    <!-- ✅ Main Container -->
    <div class="dashboard-container">

  <c:choose>
    <c:when test="${param.section == 'changePassword'}">
      <jsp:include page="adminChangePassword.jsp" />
    </c:when>
    <c:when test="${param.section == 'complaints'}">
    <jsp:include page="viewComplaintAdmin.jsp" />
</c:when>

    <c:otherwise>
      <%-- Rendering dashboard cards --%>
      <div class="card total">
        <h2>Total Complaints</h2>
        <p>${totalcomplaints}</p>
      </div>
      <div class="card pending">
  <a href="/admin/dashboard?section=complaints&status=PENDING">
    <h2>Pending</h2>
    <p>${pendingcount}</p>
  </a>
</div>

<div class="card resolved">
  <a href="/admin/dashboard?section=complaints&status=RESOLVED">
    <h2>Resolved</h2>
    <p>${resolvecount}</p>
  </a>
</div>

<div class="card rejected">
  <a href="/admin/dashboard?section=complaints&status=REJECTED">
    <h2>Rejected</h2>
    <p>${rejectcount}</p>
  </a>
</div>

      <div class="card forwarded">
        <h2>Forwarded to Block</h2>
        <p>${forwardedCount}</p>
      </div>
    </c:otherwise>
  </c:choose>

</div>
  </body>
</html>
