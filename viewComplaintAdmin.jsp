<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Complaint List</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/viewComplaintAdmin.css" />
</head>
<body>

<div class="container">
    <h2>Complaints - <c:out value="${selectedStatus}" /></h2>

    <c:if test="${not empty complaints}">
        <table class="styled-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Description</th>
                    <th>Status</th>
                    <th>Department</th>
                    <th>User Name</th>
                    <th>Village</th>
                    <th>Created At</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="complaint" items="${complaints}">
                    <tr>
                        <td>${complaint.id}</td>
                        <td>${complaint.title}</td>
                        <td>${complaint.description}</td>
                        <td>${complaint.status}</td>
                        <td>
                            <c:choose>
                                <c:when test="${complaint.department != null}">
                                    ${complaint.department.name}
                                </c:when>
                                <c:otherwise>
                                    Not Assigned
                                </c:otherwise>
                            </c:choose>
                        </td>
                        <td>${complaint.user.name}</td>
                        <td>${complaint.village.name}</td>
                        <td>${complaint.createdAtFormatted}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>

    <c:if test="${empty complaints}">
        <p class="no-data">No complaints found for status: <c:out value="${selectedStatus}" /></p>
    </c:if>
</div>

</body>
</html>
