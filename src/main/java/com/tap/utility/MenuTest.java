
     package com.tap.utility;

import com.tap.DAO.MenuDAO;
import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.model.Menu;

public class MenuTest {

    public static void main(String[] args) {

        MenuDAO dao = new MenuDAOImpl();

        Object[][] menuData = {

            // Restaurant 1
            {1,"Chicken Burger","Juicy grilled chicken burger",199.00,true,"Fast Food"},
            {1,"French Fries","Crispy salted fries",99.00,true,"Snacks"},
            {1,"Veg Burger","Fresh vegetable burger",149.00,true,"Fast Food"},
            {1,"Chocolate Shake","Rich chocolate milkshake",129.00,true,"Beverage"},

            // Restaurant 2
            {2,"Chicken Biryani","Hyderabadi chicken biryani",299.00,true,"Main Course"},
            {2,"Mutton Biryani","Spicy mutton biryani",349.00,true,"Main Course"},
            {2,"Veg Biryani","Traditional veg biryani",229.00,true,"Main Course"},
            {2,"Raita","Curd with onions",49.00,true,"Side Dish"},

            // Restaurant 3
            {3,"Masala Dosa","Crispy dosa with potato filling",120.00,true,"Breakfast"},
            {3,"Idli Vada","Soft idli and crispy vada",90.00,true,"Breakfast"},
            {3,"Poori Curry","Poori served with potato curry",110.00,true,"Breakfast"},
            {3,"Filter Coffee","South Indian filter coffee",40.00,true,"Beverage"},

            // Restaurant 4
            {4,"Paneer Butter Masala","Paneer in creamy gravy",240.00,true,"Main Course"},
            {4,"Butter Naan","Soft butter naan",45.00,true,"Bread"},
            {4,"Jeera Rice","Rice flavored with cumin",140.00,true,"Rice"},
            {4,"Gulab Jamun","Sweet dessert",70.00,true,"Dessert"},

            // Restaurant 5
            {5,"Veg Pizza","Cheesy vegetable pizza",299.00,true,"Pizza"},
            {5,"Chicken Pizza","Loaded chicken pizza",399.00,true,"Pizza"},
            {5,"Garlic Bread","Garlic bread with cheese",129.00,true,"Sides"},
            {5,"Coke","Chilled Coca-Cola",50.00,true,"Beverage"},

            // Restaurant 6
            {6,"Veg Noodles","Hakka veg noodles",180.00,true,"Chinese"},
            {6,"Chicken Noodles","Chicken hakka noodles",220.00,true,"Chinese"},
            {6,"Veg Fried Rice","Veg fried rice",190.00,true,"Chinese"},
            {6,"Gobi Manchurian","Crispy gobi manchurian",170.00,true,"Starter"},

            // Restaurant 7
            {7,"Chicken Fried Rice","Chicken fried rice",220.00,true,"Chinese"},
            {7,"Chicken Manchurian","Chicken manchurian",240.00,true,"Starter"},
            {7,"Spring Rolls","Veg spring rolls",160.00,true,"Starter"},
            {7,"Lemon Tea","Hot lemon tea",60.00,true,"Beverage"},

            // Restaurant 8
            {8,"Margherita Pizza","Classic cheese pizza",249.00,true,"Pizza"},
            {8,"Farmhouse Pizza","Loaded farmhouse pizza",349.00,true,"Pizza"},
            {8,"Cheese Pasta","Creamy cheese pasta",229.00,true,"Pasta"},
            {8,"Brownie","Chocolate brownie",120.00,true,"Dessert"},

            // Restaurant 9
            {9,"Chicken Shawarma","Arabic shawarma roll",180.00,true,"Fast Food"},
            {9,"Falafel Wrap","Veg falafel wrap",150.00,true,"Fast Food"},
            {9,"Hummus","Hummus with pita bread",140.00,true,"Starter"},
            {9,"Fresh Lime Soda","Refreshing drink",70.00,true,"Beverage"},

            // Restaurant 10
            {10,"Fish Fry","Spicy fish fry",260.00,true,"Sea Food"},
            {10,"Prawn Curry","Kerala prawn curry",320.00,true,"Sea Food"},
            {10,"Steam Rice","Steamed rice",70.00,true,"Rice"},
            {10,"Payasam","Traditional dessert",90.00,true,"Dessert"},

            // Restaurant 11
            {11,"Chicken Momos","Steamed chicken momos",170.00,true,"Snacks"},
            {11,"Veg Momos","Steamed veg momos",150.00,true,"Snacks"},
            {11,"Hot & Sour Soup","Chinese soup",120.00,true,"Soup"},
            {11,"Ice Cream","Vanilla ice cream",80.00,true,"Dessert"},

            // Restaurant 12
            {12,"Hyderabadi Haleem","Special haleem",280.00,true,"Main Course"},
            {12,"Chicken Kabab","Grilled chicken kabab",240.00,true,"Starter"},
            {12,"Rumali Roti","Soft rumali roti",35.00,true,"Bread"},
            {12,"Falooda","Royal falooda",130.00,true,"Dessert"}
        };

        for (Object[] data : menuData) {

            Menu menu = new Menu();

            menu.setRestaurantId((Integer) data[0]);
            menu.setItemName((String) data[1]);
            menu.setDescription((String) data[2]);
            menu.setPrice((Double) data[3]);
            menu.setAvailable((Boolean) data[4]);
            menu.setCategory((String) data[5]);

            int status = dao.addMenu(menu);

            if (status > 0) {
                System.out.println(menu.getItemName() + " inserted successfully.");
            } else {
                System.out.println("Failed to insert " + menu.getItemName());
            }
        }

        System.out.println("All 48 menu items inserted successfully!");
    }
}