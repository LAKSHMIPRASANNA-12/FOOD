<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="java.util.*,com.tap.model.Cart,com.tap.model.CartItem"%>

<%
Cart cart = (Cart)session.getAttribute("cart");

if(cart == null){
    response.sendRedirect("cart.jsp");
    return;
}

Map<Integer,CartItem> items = cart.getItems();

double itemTotal = 0;
double deliveryCharge = 40;
double platformFee = 10;
%>


<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">
<title>FoodHub | Checkout</title>

<style>

*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:Arial,sans-serif;
}

body{
    background:#1d1f2d;
    color:white;
}

.container{
    width:95%;
    margin:30px auto;
    display:flex;
    gap:30px;
}

.left{
    width:60%;
    background:#2d3248;
    border-radius:15px;
    padding:25px;
}

.right{
    width:40%;
    background:#2d3248;
    border-radius:15px;
    padding:25px;
}

h2{
    margin-bottom:20px;
}

.row{
    display:flex;
    gap:15px;
    margin-bottom:15px;
}

.input-box{
    flex:1;
}

.input-box label{
    display:block;
    margin-bottom:8px;
    font-weight:bold;
}

.input-box input,
.input-box textarea{

    width:100%;
    padding:12px;
    border:none;
    border-radius:8px;
    background:#3b415d;
    color:white;

}


textarea{

    resize:none;
    height:100px;

}


.payment{

    display:grid;
    grid-template-columns:repeat(2,1fr);
    gap:15px;
    margin-top:20px;

}


.payment label{

    background:#3b415d;
    padding:20px;
    border-radius:10px;
    cursor:pointer;

}


.order-item{

    display:flex;
    justify-content:space-between;
    border-bottom:1px solid #555;
    padding:15px 0;

}


.bill-row{

    display:flex;
    justify-content:space-between;
    margin:12px 0;

}


.place-btn{

    width:100%;
    padding:15px;
    background:#ff914d;
    color:white;
    border:none;
    border-radius:30px;
    font-size:18px;
    cursor:pointer;

}


.back-btn{

    display:block;
    margin-top:15px;
    text-align:center;
    padding:15px;
    border:2px solid #ff6666;
    color:#ff6666;
    text-decoration:none;
    border-radius:30px;

}

</style>

</head>


<body>


<form action="checkoutServlet" method="Get">


<div class="container">


<div class="left">


<h2>📍 Delivery Information</h2>


<div class="row">

<div class="input-box">

<label>Full Name</label>

<input type="text" name="name" required>

</div>


<div class="input-box">

<label>Phone Number</label>

<input type="text" name="phone" required>

</div>

</div>


<div class="input-box">

<label>Email</label>

<input type="email" name="email" required>

</div>


<br>


<div class="input-box">

<label>Delivery Address</label>

<textarea name="address" required></textarea>

</div>


<br>


<div class="row">


<div class="input-box">

<label>City</label>

<input type="text" name="city">

</div>


<div class="input-box">

<label>Pincode</label>

<input type="text" name="pincode">

</div>


</div>



<h2>💳 Payment Method</h2>


<div class="payment">


<label>
<input type="radio" name="payment" value="UPI" checked>
UPI Payment
</label>


<label>
<input type="radio" name="payment" value="CARD">
Card Payment
</label>


<label>
<input type="radio" name="payment" value="COD">
Cash On Delivery
</label>


<label>
<input type="radio" name="payment" value="NETBANKING">
Net Banking
</label>


</div>


</div>



<div class="right">


<h2>🛒 Order Summary</h2>



<%

for(CartItem item : items.values()){

    itemTotal += item.getTotalPrice();

%>



<div class="order-item">


<div>

<h4>
<%=item.getName()%>
</h4>


<p style="color:#aaa;">

Quantity : <%=item.getQty()%>

</p>


</div>



<div style="color:#ff6666;font-weight:bold;">

₹<%=item.getTotalPrice()%>

</div>



</div>


<%

}


double gst = itemTotal * 5 / 100;

double grandTotal = itemTotal 
        + deliveryCharge 
        + platformFee 
        + gst;


// IMPORTANT: Store without space
session.setAttribute("grandTotal", grandTotal);

%>



<hr style="margin:20px 0;border:1px solid #555;">



<h2>Bill Details</h2>



<div class="bill-row">

<span>Item Total</span>

<span>₹<%=itemTotal%></span>

</div>



<div class="bill-row">

<span>Delivery Charges</span>

<span>₹<%=deliveryCharge%></span>

</div>



<div class="bill-row">

<span>Platform Fee</span>

<span>₹<%=platformFee%></span>

</div>



<div class="bill-row">

<span>GST (5%)</span>

<span>₹<%=gst%></span>

</div>



<hr style="margin:20px 0;border:1px solid #555;">



<div class="bill-row"
style="font-size:24px;font-weight:bold;">


<span>Grand Total</span>


<span style="color:#ff914d;">

₹<%=grandTotal%>

</span>


</div>



<br>



<div style="background:#3b415d;
padding:18px;
border-radius:10px;
margin-bottom:20px;">


<h3>🚚 Estimated Delivery</h3>


<p style="margin-top:10px;color:#ccc;">

Your order will be delivered in
<b>30 - 40 minutes</b>

</p>


</div>



<input type="hidden"
name="totalAmount"
value="<%=grandTotal%>">


<button type="submit" class="place-btn">

Place Order • ₹<%=grandTotal%>

</button>



<a href="cart.jsp" class="back-btn">

← Back To Cart

</a>



</div>


</div>


</form>


</body>

</html>