package com.tap.utility;

import java.sql.Date;

import com.tap.DAOImpl.OrderDAOImpl;
import com.tap.model.Order;

public class OrderTest {

    public static void main(String[] args) {

        OrderDAOImpl dao = new OrderDAOImpl();

        Order order = new Order();

        order.setUserID(1);          // Existing user ID
        order.setRestaurantID(1);    // Existing restaurant ID
        order.setOrderDate(new java.util.Date());
        order.setTotalAmount(725.50);
        order.setStatus("Preparing");
        order.setPaymentMethod("Card");

        int result = dao.addOrder(order);

        int orderId = dao.addOrder(order);

        if(orderId > 0) {
            System.out.println("Order Added Successfully");
            System.out.println("Generated Order ID : " + orderId);
        } else {
            System.out.println("Order Not Added");
        }
    }
}