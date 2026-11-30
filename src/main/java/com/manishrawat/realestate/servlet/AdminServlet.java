package com.manishrawat.realestate.servlet;

import com.manishrawat.realestate.dao.ActivityDAO;
import com.manishrawat.realestate.dao.UserDAO;
import com.manishrawat.realestate.model.User;
import com.manishrawat.realestate.service.PropertyService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/admin")
public class AdminServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        try {
            request.setAttribute("users", new UserDAO().findAll());
            request.setAttribute("properties", new PropertyService().all());
            request.setAttribute("logs", new ActivityDAO().recent());
            request.getRequestDispatcher("/WEB-INF/views/admin/index.jsp").forward(request, response);
        } catch (Exception ex) {
            throw new ServletException("Unable to load the admin workspace.", ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        if (!isAdmin(request)) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }
        try {
            String status = request.getParameter("status");
            if (!"APPROVED".equals(status) && !"REJECTED".equals(status)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Select a valid listing status.");
                return;
            }
            new PropertyService().approve(Integer.parseInt(request.getParameter("id")), "APPROVED".equals(status));
            response.sendRedirect(request.getContextPath() + "/admin?saved=1");
        } catch (IllegalArgumentException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Select a valid listing.");
        } catch (Exception ex) {
            throw new IOException("Unable to update listing status.", ex);
        }
    }

    private boolean isAdmin(HttpServletRequest request) {
        User user = (User) request.getSession().getAttribute("user");
        return user != null && "ADMIN".equals(user.getRole());
    }
}
