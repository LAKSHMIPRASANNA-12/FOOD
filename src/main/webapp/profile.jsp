<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.tap.model.User"%>

<%
User user = (User) session.getAttribute("user");

if (user == null) {
    response.sendRedirect("Login.html");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodHub | My Profile</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    background:#1d1f2d;
    display:flex;
    justify-content:center;
    align-items:center;
    height:100vh;
}

.container{
    width:500px;
    background:#2d3248;
    border-radius:15px;
    padding:30px;
    color:white;
    box-shadow:0 0 20px rgba(0,0,0,.4);
}

h2{
    text-align:center;
    margin-bottom:25px;
    color:#ff914d;
}

.input-box{
    margin-bottom:20px;
}

.input-box label{
    display:block;
    margin-bottom:8px;
    font-weight:bold;
}

.input-box input{
    width:100%;
    padding:12px;
    border:none;
    border-radius:8px;
    background:#3b415d;
    color:white;
}

.btn{
    width:100%;
    padding:14px;
    border:none;
    border-radius:25px;
    background:#ff914d;
    color:white;
    font-size:18px;
    cursor:pointer;
}

.btn:hover{
    background:#ff7b20;
}

.home{
    display:block;
    text-align:center;
    margin-top:15px;
    color:#2ecc71;
    text-decoration:none;
    font-size:17px;
}

</style>

</head>

<body>

<div class="container">

<h2>👤 My Profile</h2>

<div class="input-box">
<label>User ID</label>
<input type="text" value="<%= user.getUserId() %>" readonly>
</div>

<div class="input-box">
<label>Name</label>
<input type="text" value="<%= user.getName() %>" readonly>
</div>

<div class="input-box">
<label>Email</label>
<input type="text" value="<%= user.getEmail() %>" readonly>
</div>

<div class="input-box">
<label>Address</label>
<input type="text" value="<%= user.getAddress() %>" readonly>
</div>

<div class="input-box">
<label>Role</label>
<input type="text" value="<%= user.getRole() %>" readonly>
</div>

<a href="restaurant" class="home">
🏠 Back to Restaurants
</a>
</div>

</body>
</html>