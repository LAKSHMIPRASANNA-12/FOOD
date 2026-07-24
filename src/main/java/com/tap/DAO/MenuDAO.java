
package com.tap.DAO;

import java.util.List;
import com.tap.model.Menu;

public interface MenuDAO {

    int addMenu(Menu m);

    Menu getMenuById(int id);

    List<Menu> getMenusByRestaurantId(int restaurantId);

    List<Menu> getAllMenus();

    int updateMenu(Menu m);

    int deleteMenu(int id);

	List<Menu> getAllMenusByRestaurant(int restaurantId);

}