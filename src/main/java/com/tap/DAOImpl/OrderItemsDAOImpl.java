package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.OrderItemsDAO;
import com.tap.model.OrderItems;
import com.tap.utility.DBConnection;

public class OrderItemsDAOImpl implements OrderItemsDAO {

    private Connection con;

    public OrderItemsDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public void addOrderItem(OrderItems item) {

        String sql = "INSERT INTO orderitem(OrderID, MenuID, Quantity, ItemTotal) VALUES(?,?,?,?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, item.getOrderID());
            ps.setInt(2, item.getMenuID());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getItemTotal());

            int x = ps.executeUpdate();

            if (x > 0) {
                System.out.println("Order Item Added Successfully");
            } else {
                System.out.println("Insert Failed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public OrderItems getOrderItem(int orderItemID) {

        String sql = "SELECT * FROM orderitem WHERE OrderItemID=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, orderItemID);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new OrderItems(
                        rs.getInt("OrderItemID"),
                        rs.getInt("OrderID"),
                        rs.getInt("MenuID"),
                        rs.getInt("Quantity"),
                        rs.getDouble("ItemTotal"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<OrderItems> getAllOrderItems() {

        List<OrderItems> list = new ArrayList<>();

        String sql = "SELECT * FROM orderitem";

        try {
            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {

                OrderItems item = new OrderItems(
                        rs.getInt("OrderItemID"),
                        rs.getInt("OrderID"),
                        rs.getInt("MenuID"),
                        rs.getInt("Quantity"),
                        rs.getDouble("ItemTotal"));

                list.add(item);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public void updateOrderItem(OrderItems item) {

        String sql = "UPDATE orderitem SET OrderID=?, MenuID=?, Quantity=?, ItemTotal=? WHERE OrderItemID=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, item.getOrderID());
            ps.setInt(2, item.getMenuID());
            ps.setInt(3, item.getQuantity());
            ps.setDouble(4, item.getItemTotal());
            ps.setInt(5, item.getOrderItemID());

            int x = ps.executeUpdate();

            if (x > 0) {
                System.out.println("Updated Successfully");
            } else {
                System.out.println("Update Failed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteOrderItem(int orderItemID) {

        String sql = "DELETE FROM orderitem WHERE OrderItemID=?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, orderItemID);

            int x = ps.executeUpdate();

            if (x > 0) {
                System.out.println("Deleted Successfully");
            } else {
                System.out.println("Delete Failed");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

