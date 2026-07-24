package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.model.Menu;
import com.tap.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO {

	private static final String INSERT_QUERY =
			"INSERT INTO menu(RestaurantID, ItemName, Description, Price, IsAvailable, Category, Images, CreatedAt, UpdatedAt, DeletedAt) "
			+ "VALUES (?, ?, ?, ?, ?, ?, ?, NOW(), NOW(), NULL)";
    private static final String GET_BY_ID =
            "SELECT * FROM menu WHERE MenuID=?";

    private static final String GET_BY_REST =
            "SELECT * FROM menu WHERE RestaurantID=? AND DeletedAt IS NULL";

    private static final String GET_ALL =
            "SELECT * FROM menu WHERE DeletedAt IS NULL";

    private static final String UPDATE_QUERY =
    		"UPDATE menu SET ItemName=?, Description=?, Price=?, IsAvailable=?, Category=?, Images=?, UpdatedAt=NOW() WHERE MenuID=?";
    private static final String DELETE_QUERY =
            "UPDATE menu SET DeletedAt=NOW() WHERE MenuID=?";

    @Override
    public int addMenu(Menu m) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(INSERT_QUERY)) {

            ps.setInt(1, m.getRestaurantId());
            ps.setString(2, m.getItemName());
            ps.setString(3, m.getDescription());
            ps.setDouble(4, m.getPrice());
            ps.setBoolean(5, m.isAvailable());
            ps.setString(6, m.getCategory());
            ps.setString(7, m.getImagePath());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public Menu getMenuById(int id) {

        Menu m = null;

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(GET_BY_ID)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                m = new Menu();

                m.setMenuId(rs.getInt("MenuID"));
                m.setRestaurantId(rs.getInt("RestaurantID"));
                m.setItemName(rs.getString("ItemName"));
                m.setDescription(rs.getString("Description"));
                m.setPrice(rs.getDouble("Price"));
                m.setAvailable(rs.getBoolean("IsAvailable"));
                m.setCategory(rs.getString("Category"));
               m.setImagePath(rs.getString("Images"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return m;
    }

    @Override
    public List<Menu> getMenusByRestaurantId(int restaurantId) {

        List<Menu> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(GET_BY_REST)) {

            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Menu m = new Menu();

                m.setMenuId(rs.getInt("MenuID"));
                m.setRestaurantId(rs.getInt("RestaurantID"));
                m.setItemName(rs.getString("ItemName"));
                m.setDescription(rs.getString("Description"));
                m.setPrice(rs.getDouble("Price"));
                m.setAvailable(rs.getBoolean("IsAvailable"));
                m.setCategory(rs.getString("Category"));
                m.setImagePath(rs.getString("Images"));

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public List<Menu> getAllMenus() {

        List<Menu> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(GET_ALL);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Menu m = new Menu();

                m.setMenuId(rs.getInt("MenuID"));
                m.setRestaurantId(rs.getInt("RestaurantID"));
                m.setItemName(rs.getString("ItemName"));
                m.setDescription(rs.getString("Description"));
                m.setPrice(rs.getDouble("Price"));
                m.setAvailable(rs.getBoolean("IsAvailable"));
                m.setCategory(rs.getString("Category"));
                m.setImagePath(rs.getString("Images"));

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    @Override
    public int updateMenu(Menu m) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_QUERY)) {

            ps.setString(1, m.getItemName());
            ps.setString(2, m.getDescription());
            ps.setDouble(3, m.getPrice());
            ps.setBoolean(4, m.isAvailable());
            ps.setString(5, m.getCategory());
            ps.setString(6, m.getImagePath());
            ps.setInt(7, m.getMenuId());

            result = ps.executeUpdate();
            System.out.println("Rows Updated = " + result);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public int deleteMenu(int id) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(DELETE_QUERY)) {

            ps.setInt(1, id);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public List<Menu> getAllMenusByRestaurant(int restaurantId) {

        List<Menu> list = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
                PreparedStatement ps = con.prepareStatement(GET_BY_REST)) {

            ps.setInt(1, restaurantId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Menu m = new Menu();

                m.setMenuId(rs.getInt("MenuID"));
                m.setRestaurantId(rs.getInt("RestaurantID"));
                m.setItemName(rs.getString("ItemName"));
                m.setDescription(rs.getString("Description"));
                m.setPrice(rs.getDouble("Price"));
                m.setAvailable(rs.getBoolean("IsAvailable"));
                m.setCategory(rs.getString("Category"));
                m.setImagePath(rs.getString("Images"));

                list.add(m);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

	public Menu getMenu(int menuId) {
		// TODO Auto-generated method stub
		return null;
	}

	
}
