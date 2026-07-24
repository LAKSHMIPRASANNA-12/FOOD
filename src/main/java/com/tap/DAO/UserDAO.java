package com.tap.DAO;

import java.util.List;
import com.tap.model.User;

public interface UserDAO {

    int insertUser(User user);

    int updateUser(User user);

    int deleteUser(int userId);

    User getUser(int userId);

    User getUserBYUsername(String name);

    List<User> getAllUsers();

	int addUser(User user);
}