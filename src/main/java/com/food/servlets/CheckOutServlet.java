package com.food.servlets;

import java.io.IOException;
import java.util.Date;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.DAOImpl.OrderItemsDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Order;
import com.tap.model.OrderItems;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkoutServlet")
public class CheckOutServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	        throws ServletException, IOException {

        HttpSession session = req.getSession();

        User user = (User) session.getAttribute("user");
        Cart cart = (Cart) session.getAttribute("cart");
        Integer restaurantId = (Integer) session.getAttribute("restaurantId");
        Double grandTotal = (Double) session.getAttribute("grandTotal");

        System.out.println("===== CheckOutServlet =====");
        System.out.println("User : " + user);
        System.out.println("Cart : " + cart);
        System.out.println("Restaurant ID : " + restaurantId);
        System.out.println("Grand Total : " + grandTotal);

        if (user == null) {

            session.setAttribute("redirectAfterLogin", "checkout.jsp");
            resp.sendRedirect("Login.html");
            return;
        }

        if (cart == null || cart.getItems().isEmpty()) {
            resp.sendRedirect("cart.jsp");
            return;
        }

        String payment = req.getParameter("payment");

        if (payment == null || payment.isEmpty()) {
            payment = "COD";
        }

        Order order = new Order(
                user.getUserId(),
                restaurantId,
                new Date(),
                grandTotal,
                "Pending",
                payment
        );

        OrderDAOImpl orderDAO = new OrderDAOImpl();

        int orderId = orderDAO.addOrder(order);

        System.out.println("Order ID : " + orderId);

        if (orderId > 0) {

            OrderItemsDAOImpl orderItemsDAO = new OrderItemsDAOImpl();

            for (CartItem item : cart.getItems().values()) {

                OrderItems orderItem = new OrderItems(
                        orderId,
                        item.getMenuId(),
                        item.getQty(),
                        item.getTotalPrice()
                );

                orderItemsDAO.addOrderItem(orderItem);
            }

            session.setAttribute("orderId", orderId);

            session.removeAttribute("cart");
            session.removeAttribute("restaurantId");
            session.removeAttribute("grandTotal");

            resp.sendRedirect("conformation.jsp");

        } else {

            resp.sendRedirect("checkout.jsp");
        }
    }
}