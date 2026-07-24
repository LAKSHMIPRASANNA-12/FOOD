<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.*,com.tap.model.Cart,com.tap.model.CartItem"%>

<%
Cart cart = (Cart)session.getAttribute("cart");

if(cart == null){
    cart = new Cart();
    session.setAttribute("cart", cart);
}

Map<Integer,CartItem> items = cart.getItems();

double grandTotal = 0;
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>FoodHub | Cart</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial, Helvetica, sans-serif;
}

body{
    background:#1d1f2d;
    color:white;
}

.navbar{
    height:70px;
    background:#252839;
    display:flex;
    justify-content:space-between;
    align-items:center;
    padding:0 70px;
}

.logo{
    font-size:34px;
    color:#ff5b5b;
    font-weight:bold;
}

.nav-links{
    list-style:none;
    display:flex;
}

.nav-links li{
    margin-left:30px;
}

.nav-links a{
    color:white;
    text-decoration:none;
}

.container{
    width:82%;
    margin:40px auto;
}

.container h1{
    font-size:48px;
}

.container p{
    margin:10px 0 25px;
    color:#c8c8c8;
}

table{
    width:100%;
    border-collapse:collapse;
    background:#31354c;
    border-radius:15px;
    overflow:hidden;
}

th{
    background:#3c4161;
    padding:18px;
}

td{
    text-align:center;
    padding:20px;
    border-bottom:1px solid #4a4a4a;
}

.item-name{
    font-weight:bold;
}

.price{
    color:#ff6d6d;
    font-weight:bold;
}

.quantity-box{
    display:flex;
    justify-content:center;
    align-items:center;
    gap:12px;
}

.quantity-box form{
    display:inline;
}

.qty-btn{
    width:35px;
    height:35px;
    border:none;
    border-radius:50%;
    background:#ffd59c;
    cursor:pointer;
    font-size:18px;
    font-weight:bold;
}

.quantity{
    font-size:18px;
    font-weight:bold;
}

.remove-btn{
    padding:10px 20px;
    background:none;
    border:2px solid #ff5b5b;
    color:#ff5b5b;
    border-radius:25px;
    cursor:pointer;
}

.total-box{
    margin-top:20px;
    background:#31354c;
    border-radius:15px;
    padding:25px;
    display:flex;
    justify-content:space-between;
    font-size:28px;
    font-weight:bold;
}

.buttons{
    margin-top:30px;
    display:flex;
    justify-content:space-between;
}

.add-more-btn,
.checkout-btn{

    text-decoration:none;
    padding:15px 35px;
    border-radius:30px;
    font-size:18px;
    font-weight:bold;
    transition:0.3s;
}

/* Add More Items Button */
.add-more-btn{

    background:#28a745;
    color:white;
    box-shadow:0 4px 10px rgba(40,167,69,.4);
}

.add-more-btn:hover{

    background:#218838;
    transform:translateY(-2px);
}

/* Checkout Button */
.checkout-btn{

    background:#ff914d;
    color:white;
    box-shadow:0 4px 10px rgba(255,145,77,.4);
}

.checkout-btn:hover{

    background:#ff7b20;
    transform:translateY(-2px);
}

</style>

</head>

<body>

<div class="navbar">

<div class="logo">FoodHub</div>

<ul class="nav-links">

<li><a href="Login.html">Login</a></li>
<li><a href="Register.html">Sign Up</a></li>
<li><a href="profile.jsp">Profile</a></li>

</ul>

</div>

<div class="container">

<h1>Your Cart</h1>

<p>Review your selected food items</p>

<table>

<tr>

<th>Item</th>
<th>Price</th>
<th>Quantity</th>
<th>Total</th>
<th>Action</th>

</tr>

<%
if(items.isEmpty()){
%>

<tr>

<td colspan="5" class="empty">
Your Cart is Empty
</td>

</tr>

<%
}
else{

for(CartItem item : items.values()){

grandTotal += item.getTotalPrice();
%>

<tr>

<td class="item-name">
<%=item.getName()%>
</td>

<td class="price">
₹<%=item.getPrice()%>
</td>

<td>

<div class="quantity-box">

<form action="cartServlet" method="post">

<input type="hidden" name="menuId" value="<%=item.getMenuId()%>">

<input type="hidden" name="restaurantId" value="<%=item.getRestaurantId()%>">

<input type="hidden" name="action" value="update">

<input type="hidden" name="quantity" value="<%=item.getQty()-1%>">

<button class="qty-btn">-</button>

</form>

<span class="quantity">

<%=item.getQty()%></span>

<form action="cartServlet" method="post">

<input type="hidden" name="menuId"
value="<%=item.getMenuId()%>">

<input type="hidden" name="restaurantId"
value="<%=item.getRestaurantId()%>">

<input type="hidden" name="action" value="update">

<input type="hidden" name="quantity"
value="<%=item.getQty()+1%>">

<button class="qty-btn">+</button>

</form>

</div>

</td>

<td class="price">

₹<%=item.getTotalPrice()%>

</td>

<td>
<form action="cartServlet" method="post">

    <input type="hidden" name="action" value="remove">

    <input type="hidden" name="menuId" value="<%=item.getMenuId()%>">

    <input type="hidden" name="restaurantId" value="<%=item.getRestaurantId()%>">

    <button class="remove-btn" type="submit">
        Remove
    </button>

</form>


</td>

</tr>

<%
}
}
%>

</table>

<div class="total-box">

<span>Grand Total</span>

<span class="price">

₹<%=grandTotal%>

</span>

</div>

<div class="buttons">

<a class="add-more-btn"
   href="menu?restaurantId=<%= session.getAttribute("restaurantId") %>">
    Add More Items
</a>
<a href="checkout.jsp" class="checkout-btn">
Proceed to Checkout
</a>

</div>

</body>
</html>