package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.File;
import java.io.IOException;
import java.util.Date;

@WebServlet("/filebrowser")
public class FileBrowserServlet extends HttpServlet {
    private static final String BASE_DIR = "C:\\Student\\filemanager\\";
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String username = (String) session.getAttribute("user");
        String userHome = BASE_DIR + username;

        String path = req.getParameter("path");
        if (path == null || path.isBlank() || !new File(path).getAbsolutePath().startsWith(userHome)){
            path = userHome;
        }

        File current = new File(path);

        if (!current.exists() || !current.isDirectory() || !current.getAbsolutePath().startsWith(userHome)) {
            resp.setContentType("text/plain; charset=UTF-8");
            resp.getWriter().println("Некорректный путь или доступ запрещен: " + path);
            return;
        }

        File[] files = current.listFiles();

        req.setAttribute("path", current.getAbsolutePath());
        req.setAttribute("generatedAt", new Date());
        req.setAttribute("files", files);

        req.getRequestDispatcher("/filebrowser.jsp")
                .forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
