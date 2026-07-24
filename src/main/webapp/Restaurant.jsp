<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.List, com.tap.model.Restaurant" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>FoodHub</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    background:#181824;
    color:white;
}

/* ================= NAVBAR ================= */

.navbar{
    width:100%;
    background:#1f1f2e;
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:15px 8%;
    position:sticky;
    top:0;
    z-index:1000;
    box-shadow:0 2px 10px rgba(0,0,0,.4);
}

.logo{
    font-size:30px;
    font-weight:bold;
    color:#ff8a00;
}

.logo span{
    color:#ffffff;
}

.nav-links{
    display:flex;
    align-items:center;
    gap:15px;
}

.nav-links a{
    text-decoration:none;
    color:white;
    font-size:17px;
    padding:10px 16px;
    border-radius:8px;
    transition:0.3s;
}

.nav-links a:hover{
    background:#ff8a00;
    color:white;
}

.signup{
    background:#ff5e62;
}

.signup:hover{
    background:#ff8a00 !important;
}

/* ================= HEADER ================= */

.header{
    text-align:center;
    padding:40px;
    background:linear-gradient(to right,#ff8a00,#ff5e62);
}

.header h1{
    font-size:40px;
}

.header p{
    margin-top:10px;
}

/* ================= RESTAURANT CARDS ================= */

.container{
    width:90%;
    margin:40px auto;
    display:grid;
    grid-template-columns:repeat(4,1fr);
    gap:25px;
}

.card{
    background:#24243b;
    border-radius:15px;
    overflow:hidden;
    transition:.3s;
    box-shadow:0 4px 12px rgba(0,0,0,.4);
}

.card:hover{
    transform:translateY(-8px);
}

.card img{
    width:100%;
    height:180px;
    object-fit:cover;
}

.content{
    padding:15px;
}

.content h2{
    font-size:24px;
    margin-bottom:8px;
}

.cuisine{
    color:#ff5b6a;
    font-size:16px;
    margin-bottom:10px;
}

.address{
    font-size:14px;
    color:#ddd;
    margin-bottom:10px;
}

.bottom{
    display:flex;
    justify-content:space-between;
    margin:15px 0;
}

.rating{
    background:#00b14f;
    padding:5px 10px;
    border-radius:20px;
}

.time{
    color:#ffb347;
    font-weight:bold;
}

.menu-btn{
    display:block;
    width:100%;
    margin-top:10px;
    padding:12px;
    background:linear-gradient(#F0642B);
    color:white;
    text-decoration:none;
    text-align:center;
    border-radius:8px;
    font-size:16px;
    font-weight:bold;
    transition:0.3s;
    box-shadow:0 4px 10px rgba(40,167,69,0.4);
}

.menu-btn:hover{
    background:linear-gradient(#F0642B);
    transform:translateY(-3px);
    box-shadow:0 6px 15px rgba(40,167,69,0.5);
}

.menu-btn:active{
    transform:scale(0.98);
}

</style>

</head>

<body>

<!-- ================= NAVBAR ================= -->

<nav class="navbar">

    <div class="logo">
        Food<span>Hub</span>
    </div>

    <div class="nav-links">
        <a href="Home.html"> Home</a>
        <a href="cart.jsp"> Cart</a>
        <a href="profile.jsp"> Profile</a>
        <a href="Login.html"> Sign In</a>
<a href="Register.html" class="signup">Sign Up</a>
    </div>

</nav>

<!-- ================= HEADER ================= -->

<div class="header">
    <h1>Popular Restaurants</h1>
    <p>Choose your favourite restaurant and enjoy quick delivery</p>
</div>

<!-- ================= RESTAURANTS ================= -->

<div class="container">

<%
List<Restaurant> allRestaurants=(List<Restaurant>)request.getAttribute("allRestaurants");

for(Restaurant restaurant : allRestaurants){
%>

<div class="card">

    <img src="<%=restaurant.getImagePath()%>">

    <div class="content">

        <h2><%=restaurant.getName()%></h2>

        <p class="cuisine"><%=restaurant.getCuisineType()%></p>

        <p class="address"><%=restaurant.getAddress()%></p>

        <div class="bottom">
            <span class="rating">⭐ <%=restaurant.getRating()%></span>

            <span class="time"><%=restaurant.getDeliveryTime()%> mins</span>
        </div>

   <a href="menu?restaurantId=<%=restaurant.getRestaurantId()%>" class="menu-btn">
    View Menu
</a>

    </div>

</div>

<%
}
%>

</div>

</body>
</html>