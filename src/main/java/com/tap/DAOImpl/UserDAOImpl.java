package com.tap.DAOImpl;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.UserDAO;
import com.tap.model.User;
import com.tap.utility.DBConnection;

public  class UserDAOImpl implements UserDAO {

    private static final String INSERT_QUERY =
            "INSERT INTO user(name,email,password,address,role,createDate,lastLoginDate) VALUES(?,?,?,?,?,?,?)";

    private static final String UPDATE_QUERY =
            "UPDATE user SET name=?,email=?,password=?,address=?,role=?,lastLoginDate=? WHERE userId=?";

    private static final String DELETE_QUERY =
            "DELETE FROM user WHERE userId=?";

    private static final String GET_USER_QUERY =
            "SELECT * FROM user WHERE userId=?";

    private static final String GET_ALL_USERS_QUERY =
            "SELECT * FROM user";

    private static final String GET_USER_BY_USERNAME =
            "SELECT * FROM user WHERE name=?";

    @Override
    public int insertUser(User user) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_QUERY)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getAddress());
            ps.setString(5, user.getRole());

            Timestamp now = new Timestamp(System.currentTimeMillis());

            ps.setTimestamp(6, now);
            ps.setTimestamp(7, now);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public int updateUser(User user) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(UPDATE_QUERY)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getAddress());
            ps.setString(5, user.getRole());
            ps.setTimestamp(6, user.getLastLoginDate());
            ps.setInt(7, user.getUserId());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public int deleteUser(int userId) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(DELETE_QUERY)) {

            ps.setInt(1, userId);

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }

    @Override
    public User getUser(int userId) {

        User user = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_USER_QUERY)) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setAddress(rs.getString("address"));
                user.setRole(rs.getString("role"));
                user.setCreateDate(rs.getTimestamp("createDate"));
                user.setLastLoginDate(rs.getTimestamp("lastLoginDate"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }

    @Override
    public List<User> getAllUsers() {

        List<User> users = new ArrayList<>();

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_ALL_USERS_QUERY);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                User user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setAddress(rs.getString("address"));
                user.setRole(rs.getString("role"));
                user.setCreateDate(rs.getTimestamp("createDate"));
                user.setLastLoginDate(rs.getTimestamp("lastLoginDate"));

                users.add(user);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return users;
    }

    @Override
    public User getUserBYUsername(String name) {

        User user = null;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(GET_USER_BY_USERNAME)) {

            ps.setString(1, name);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                user = new User();

                user.setUserId(rs.getInt("userId"));
                user.setName(rs.getString("name"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setAddress(rs.getString("address"));
                user.setRole(rs.getString("role"));
                user.setCreateDate(rs.getTimestamp("createDate"));
                user.setLastLoginDate(rs.getTimestamp("lastLoginDate"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return user;
    }

    @Override
    public int addUser(User user) {

        int result = 0;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(INSERT_QUERY)) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());
            ps.setString(4, user.getAddress());

            if (user.getRole() == null || user.getRole().isEmpty()) {
                ps.setString(5, "Customer");
            } else {
                ps.setString(5, user.getRole());
            }

            Timestamp now = new Timestamp(System.currentTimeMillis());

            ps.setTimestamp(6, now);
            ps.setTimestamp(7, now);

            result = ps.executeUpdate();

            System.out.println("Rows Inserted : " + result);

        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
	
	
}