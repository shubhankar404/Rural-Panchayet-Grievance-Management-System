<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
  <head>
    <title>Panchayat Grivence System</title>
    <link rel="stylesheet" type="text/css" href="/css/index.css" />
  </head>
  <body>
  <div class="gov-header">
      <h2>Rural Panchayat Complaint Management System</h2>
    </div>
    <div class="container">
      <marquee
        behavior="scroll"
        direction="left"
        style="color: rgb(212, 13, 13)"
        scrollamount="10"
      >
        Welcome to the Rural Panchayat Complaint Management System
      </marquee>
      <h1>Rural Panchayat Complaint Management System</h1>
      <p><b>Please choose your role</b></p>

      <div class="login-options">
        <div class="dropdown">
          <button class="dropbtn" style="background-color: #8080ff">
            User
          </button>
          <div class="dropdown-content">
            <a href="/user/login">Login</a>
            <a href="/user/register">Register</a>
          </div>
        </div>

        <div class="dropdown">
          <button class="dropbtn" style="background-color: rgb(245, 164, 15)">
            Admin
          </button>	
          <div class="dropdown-content">
            <a href="/admin/login">Login</a>
            <a href="/admin/register">Register</a>

            <!-- No public register link for admin -->
          </div>
        </div>

        <div class="dropdown">
          <button class="dropbtn" style="background-color: rgb(22, 158, 22)">
            SuperAdmin
          </button>
          <div class="dropdown-content">
            <a href="/super/admin/login">Login</a>
            <a href="/super/admin/register">Register</a>
            <!-- No public register link for superadmin -->
          </div>
        </div>
      </div>
    </div>
  </body>
</html>
