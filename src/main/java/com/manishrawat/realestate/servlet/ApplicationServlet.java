package com.manishrawat.realestate.servlet;

import com.manishrawat.realestate.dao.ApplicationDAO;
import com.manishrawat.realestate.model.User;
import com.manishrawat.realestate.thread.NotificationWorker;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/application")
public class ApplicationServlet extends HttpServlet {
    private final ApplicationDAO dao = new ApplicationDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            User user = (User) request.getSession().getAttribute("user");
            switch (user.getRole()) {
                case "TENANT" -> request.setAttribute("applications", dao.forTenant(user.getId()));
                case "MANAGER" -> request.setAttribute("applications", dao.forManager(user.getId()));
                case "ADMIN" -> request.setAttribute("applications", dao.all());
                default -> {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }
            }
            request.getRequestDispatcher("/WEB-INF/views/applications.jsp").forward(request, response);
        } catch (Exception ex) {
            throw new ServletException("Unable to load rental applications.", ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User user = (User) request.getSession().getAttribute("user");
        String action = request.getParameter("action");
        try {
            if ("apply".equals(action)) {
                if (!"TENANT".equals(user.getRole())) {
                    response.sendError(HttpServletResponse.SC_FORBIDDEN);
                    return;
                }
                String message = request.getParameter("message");
                if (message == null || message.isBlank() || message.length() > 2_000) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Enter a message under 2000 characters.");
                    return;
                }
                boolean applied = dao.apply(
                        Integer.parseInt(request.getParameter("propertyId")), user.getId(), message.trim());
                if (!applied) {
                    response.sendError(HttpServletResponse.SC_CONFLICT,
                            "This listing is unavailable or you have already applied.");
                    return;
                }
                response.sendRedirect(request.getContextPath() + "/application?submitted=1");
                return;
            }

            if (!"ADMIN".equals(user.getRole()) && !"MANAGER".equals(user.getRole())) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN);
                return;
            }
            int tenantId = dao.updateStatus(
                    Integer.parseInt(request.getParameter("id")), request.getParameter("status"), user);
            NotificationWorker.submit(tenantId, "Your rental application status was updated to "
                    + request.getParameter("status") + ".");
            response.sendRedirect(request.getContextPath() + "/application?saved=1");
        } catch (IllegalArgumentException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid application request.");
        } catch (Exception ex) {
            throw new IOException("Unable to update the rental application.", ex);
        }
    }
}
