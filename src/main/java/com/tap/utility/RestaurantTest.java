package com.tap.utility;

import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.DAOImpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

public class RestaurantTest {

    public static void main(String[] args) {

        RestaurantDAO dao = new RestaurantDAOImpl();

        // ------------------ INSERT ------------------
        Restaurant r = new Restaurant();

        r.setName("KFC");
        r.setCuisineType("Fast Food");
        r.setDeliveryTime("30 mins");
        r.setAddress("Bangalore");
        r.setAdminUserId(1);
        r.setRating(4.5);
        r.setActive(true);
        r.setImagePath("images/kfc.jpg");

        int result = dao.addRestaurant(r);

        if (result > 0) {
            System.out.println("Restaurant Inserted Successfully");
        } else {
            System.out.println("Insertion Failed");
        }

        // ------------------ GET BY ID ------------------
        Restaurant restaurant = dao.getRestaurantById(1);

        if (restaurant != null) {

            System.out.println("\nRestaurant Details");
            System.out.println("-------------------------");
            System.out.println("ID : " + restaurant.getRestaurantId());
            System.out.println("Name : " + restaurant.getName());
            System.out.println("Cuisine : " + restaurant.getCuisineType());
            System.out.println("Delivery : " + restaurant.getDeliveryTime());
            System.out.println("Address : " + restaurant.getAddress());
            System.out.println("Admin ID : " + restaurant.getAdminUserId());
            System.out.println("Rating : " + restaurant.getRating());
            System.out.println("Active : " + restaurant.isActive());
            System.out.println("Image : " + restaurant.getImagePath());
        }

        // ------------------ GET ALL ------------------
        System.out.println("\nAll Restaurants");
        System.out.println("-------------------------");

        List<Restaurant> list = dao.getAllRestaurants();

        for (Restaurant res : list) {

            System.out.println(res.getRestaurantId() + " | "
                    + res.getName() + " | "
                    + res.getCuisineType() + " | "
                    + res.getDeliveryTime() + " | "
                    + res.getAddress() + " | "
                    + res.getRating() + " | "
                    + res.getImagePath());
        }

        // ------------------ UPDATE ------------------
        Restaurant update = dao.getRestaurantById(1);

        if (update != null) {

            update.setName("KFC Updated");
            update.setCuisineType("Chicken");
            update.setDeliveryTime("25 mins");
            update.setAddress("Whitefield");
            update.setAdminUserId(1);
            update.setRating(4.8);
            update.setActive(true);
            update.setImagePath("images/kfc_new.jpg");

            int status = dao.updateRestaurant(update);

            if (status > 0) {
                System.out.println("\nRestaurant Updated Successfully");
            } else {
                System.out.println("\nUpdate Failed");
            }
        }

        // ------------------ DELETE ------------------
        int delete = dao.deleteRestaurant(5);

        if (delete > 0) {
            System.out.println("\nRestaurant Deleted Successfully");
        } else {
            System.out.println("\nDelete Failed");
        }
    }
}