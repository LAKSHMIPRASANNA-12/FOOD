package com.tap.DAO;

import java.util.List;
import com.tap.model.Restaurant;

public interface RestaurantDAO {

    int addRestaurant(Restaurant r);

    Restaurant getRestaurantById(int id);

    List<Restaurant> getAllRestaurants();

    int updateRestaurant(Restaurant r);

    int deleteRestaurant(int id);
}