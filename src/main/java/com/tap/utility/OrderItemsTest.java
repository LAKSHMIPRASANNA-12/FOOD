package com.tap.utility;

import com.tap.DAOImpl.OrderItemsDAOImpl;
import com.tap.model.OrderItems;

public class OrderItemsTest {

    public static void main(String[] args) {

        OrderItemsDAOImpl dao = new OrderItemsDAOImpl();

        OrderItems item = new OrderItems(0, 0, 0, 0);

        item.setOrderID(2);
        item.setMenuID(2);
        item.setQuantity(3);
        item.setItemTotal(450.0);

        dao.addOrderItem(item);
    }
}
