<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
Integer orderId = (Integer) session.getAttribute("orderId");

if(orderId == null){
    orderId = 0;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodHub | Order Confirmation</title>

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
    border-radius:20px;
    padding:40px;
    text-align:center;
    box-shadow:0 10px 25px rgba(0,0,0,.4);
}

.icon{
    width:100px;
    height:100px;
    background:#2ecc71;
    border-radius:50%;
    margin:auto;
    display:flex;
    justify-content:center;
    align-items:center;
    font-size:55px;
    color:white;
}

h1{
    color:#2ecc71;
    margin-top:20px;
}

p{
    color:#ddd;
    margin-top:15px;
    font-size:18px;
}

.order-id{
    color:#ff914d;
    font-size:24px;
    margin-top:20px;
    font-weight:bold;
}

.time{
    color:#ffd54f;
    margin-top:20px;
    font-size:20px;
}

.btn{
    display:inline-block;
    margin-top:30px;
    padding:15px 30px;
    text-decoration:none;
    border-radius:30px;
    color:white;
    background:#ff914d;
}

.btn:hover{
    background:#ff7b20;
}

</style>

</head>

<body>

<div class="container">

<div class="icon">
✓
</div>

<h1>Order Placed Successfully!</h1>

<p>Thank you for choosing <b>FoodHub</b>.</p>

<p>Your order has been placed successfully.</p>

<div class="order-id">
Order ID : #<%=orderId%>
</div>

<div class="time">
🚚 Estimated Delivery : 30 - 40 Minutes
</div>



</div>

</body>
</html>