package com.example.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.IOException;
import java.util.Date;

@WebServlet("/filebrowser")
public class FileBrowserServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getParameter("path");
        if (path == null || path.isBlank()){
            path = System.getProperty("user.home");
        }

        File current = new File(path);

        if(!current.exists() || !current.isDirectory()){
            resp.setContentType("text/plain; charset=UTF-8");
            resp.getWriter().println("Некорректный путь: " + path);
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
        super.doPost(req, resp);
    }
}
