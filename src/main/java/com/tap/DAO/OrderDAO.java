
package com.tap.DAO;

import java.util.List;
import com.tap.model.Order;

public interface OrderDAO {

    int addOrder(Order order);

    Order getOrderById(int orderId);

    List<Order> getAllOrders();

    boolean updateOrder(Order order);

    boolean deleteOrder(int orderId);
}