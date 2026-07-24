package com.tap.DAO;

import java.util.List;

import com.tap.model.OrderItems;

public interface OrderItemsDAO {

    void addOrderItem(OrderItems item);

    void updateOrderItem(OrderItems item);

    void deleteOrderItem(int orderItemID);

    OrderItems getOrderItem(int orderItemID);

    List<OrderItems> getAllOrderItems();
}
