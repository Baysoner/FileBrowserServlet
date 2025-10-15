package com.example.servlet;

import com.example.dao.UserDAO;
import com.example.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.File;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();

    private static final String BASE_DIR = "C:/Student/filemanager/";

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        super.doGet(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String login = req.getParameter("login");
        String password = req.getParameter("password");
        String email = req.getParameter("email");

        User user = new User();
        user.setLogin(login);
        user.setPassword(password);
        user.setEmail(email);

        try {
            userDAO.save(user);
            new File("C:/Student/filemanager/" + login).mkdir();
            resp.sendRedirect("login");
        } catch (Exception e){
            req.setAttribute("error", "Пользователь с таким логином уже существует или ошибка при сохранении");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        }
    }
}
