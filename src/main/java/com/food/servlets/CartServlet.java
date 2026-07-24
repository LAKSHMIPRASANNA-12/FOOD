
    package com.food.servlets;

import java.io.IOException;

import com.tap.DAOImpl.MenuDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cartServlet")
public class CartServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();

        Cart cart = (Cart) session.getAttribute("cart");

        int newRestaurantId =
                Integer.parseInt(req.getParameter("restaurantId"));

        Integer restaurantId =
                (Integer) session.getAttribute("restaurantId");

        if (cart == null || restaurantId == null || restaurantId != newRestaurantId) {

            cart = new Cart();

            session.setAttribute("cart", cart);

            session.setAttribute("restaurantId", newRestaurantId);
        }

        String action = req.getParameter("action");

        if ("add".equals(action)) {

            addItemToCart(req, cart);

        }
        else if ("update".equals(action)) {

            updateItemToCart(req, cart);

        }
        else if ("remove".equals(action)) {

            removeItemToCart(req, cart);

        }

        RequestDispatcher rd = req.getRequestDispatcher("cart.jsp");
        rd.forward(req, resp);
    }

    private void addItemToCart(HttpServletRequest req, Cart cart) {

        int menuId = Integer.parseInt(req.getParameter("menuId"));

        MenuDAOImpl dao = new MenuDAOImpl();

        Menu menu = dao.getMenuById(menuId);

        CartItem cartItem = new CartItem(
                menu.getMenuId(),
                menu.getRestaurantId(),
                menu.getItemName(),
                menu.getPrice(),
                1
        );

        cart.addItem(cartItem);
    }

    private void updateItemToCart(HttpServletRequest req, Cart cart) {

        int menuId = Integer.parseInt(req.getParameter("menuId"));

        int quantity = Integer.parseInt(req.getParameter("quantity"));

        cart.updateItem(menuId, quantity);
    }

    private void removeItemToCart(HttpServletRequest req, Cart cart) {

        int menuId = Integer.parseInt(req.getParameter("menuId"));

        cart.removeItem(menuId);
    }
}