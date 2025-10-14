package com.example.servlet;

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

        if (login == null || login.isBlank() || password == null || password.isBlank() || email == null || email.isBlank()) {
            req.setAttribute("error", "Все поля обязательны");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        }

        if(LoginServlet.USERS.containsKey(login)){
            req.setAttribute("error", "Пользователь уже существует");
            req.getRequestDispatcher("/register.jsp").forward(req, resp);
        }

        LoginServlet.USERS.put(login,password);
        LoginServlet.EMAILS.put(login,email);

        File userDir = new File(BASE_DIR + login);
        if(!userDir.exists()){
            userDir.mkdirs();
        }

        HttpSession session = req.getSession();
        session.setAttribute("user", login);

        resp.sendRedirect("filebrowser");
    }


}
