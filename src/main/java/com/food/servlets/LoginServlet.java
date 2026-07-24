package com.food.servlets;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String password = req.getParameter("password");

        HttpSession session = req.getSession();

        UserDAOImpl dao = new UserDAOImpl();

        User user = dao.getUserBYUsername(name);

        if (user == null) {
            resp.sendRedirect("Login.html");
            return;
        }

        if (BCrypt.checkpw(password, user.getPassword())) {

            session.setAttribute("user", user);

            System.out.println("Login Success");
            System.out.println("Session User : " + user);
            resp.sendRedirect("checkoutServlet");

        } else {

            resp.sendRedirect("Login.html");
        }
    }
}