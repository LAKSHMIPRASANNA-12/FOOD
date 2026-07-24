<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List, com.tap.model.Menu"%>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1.0">
<title>FoodHub Menu</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: Arial, Helvetica, sans-serif;
}

body {
	background: #181824;
}

/* Navbar */
.navbar {
	width: 100%;
	background: #202030;
	display: flex;
	justify-content: space-between;
	align-items: center;
	padding: 15px 8%;
	position: sticky;
	top: 0;
}

.logo {
	color: #ff9800;
	font-size: 32px;
	font-weight: bold;
}

.logo span {
	color: white;
}

.nav-links a {
	text-decoration: none;
	color: white;
	margin-left: 20px;
	font-size: 17px;
	transition: .3s;
}

.nav-links a:hover {
	color: #ff9800;
}

/* Header */
.header {
	background: linear-gradient(90deg, #ff9800, #ff5252);
	color: white;
	text-align: center;
	padding: 40px;
}

.header h1 {
	font-size: 42px;
}

.header p {
	margin-top: 10px;
	font-size: 18px;
}

/* Menu */
.container {
	width: 90%;
	margin: 40px auto;
	display: grid;
	grid-template-columns: repeat(auto-fit, minmax(260px, 1fr));
	gap: 25px;
}

.card {
	background: #24243b;
	border-radius: 15px;
	overflow: hidden;
	box-shadow: 0 5px 15px rgba(0, 0, 0, .4);
	transition: .3s;
}

.card:hover {
	transform: translateY(-8px);
}

.card img {
	width: 100%;
	height: 200px;
	object-fit: cover;
}

.content {
	padding: 18px;
}

.content h2 {
	color: white;
	margin-bottom: 10px;
}

.category {
	color: #ff9800;
	font-weight: bold;
	margin-bottom: 8px;
}

.description {
	color: #d6d6d6;
	font-size: 14px;
	margin-bottom: 15px;
}

.bottom {
	display: flex;
	justify-content: space-between;
	align-items: center;
	margin-bottom: 15px;
}

.price {
	color: #00e676;
	font-size: 22px;
	font-weight: bold;
}

button {
	width: 100%;
	padding: 12px;
	border: none;
	background: #3949ab;
	color: white;
	border-radius: 8px;
	font-size: 16px;
	cursor: pointer;
}

button:hover {
	background: #283593;
}
</style>

</head>

<body>

	<nav class="navbar">

		<div class="logo">
			Food<span>Hub</span>
		</div>

		<div class="nav-links">
			<a href="restaurent">Restaurants</a>
			  <a href="cart.jsp">Cart</a>
			<a href="profile.jsp">Profile</a>
			 <a href="Login.html">Login</a>
		</div>

	</nav>

	<div class="header">

		<h1>Restaurant Menu</h1>

		<p>Fresh • Delicious • Fast Delivery</p>

	</div>
	<div class="container">
		<% 
List<Menu> allMenuByRestaurant = (List<Menu>)request.getAttribute("allMenuByRestaurant");
		
for(Menu menu :allMenuByRestaurant) {
	
%>
		<div class="card">

			<img src="<%=menu.getImagePath()%>">

			<div class="content">
				<h2><%=menu.getItemName() %></h2>
				<p class="description"><%=menu.getDescription() %></p>
				<div class="bottom">
					<span class="price"><%=menu.getDescription() %></span>
				</div>
				
				<form action="cartServlet" method="post">
				
				<input type="hidden" name="menuId" value=<%=menu.getMenuId() %>>
				<input type="hidden" name="restaurantId" value=<%=menu.getRestaurantId() %>>
				<input type="hidden" name="qty" value=1>
				<input type="hidden" name=action value=add>
				<input type=submit value="Add to cart">	
				</form>
			</div>
		</div>
		<%
}
%>

	</div>

</body>
</html>