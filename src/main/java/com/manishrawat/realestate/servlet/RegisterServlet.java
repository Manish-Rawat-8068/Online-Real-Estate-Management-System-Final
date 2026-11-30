package com.manishrawat.realestate.servlet;

import com.manishrawat.realestate.service.AuthService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final AuthService auth = new AuthService();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        try {
            boolean registered = auth.register(
                    request.getParameter("name"),
                    request.getParameter("email"),
                    request.getParameter("password"),
                    request.getParameter("phone"));

            String result = registered ? "registered=1" : "error=Please%20check%20your%20registration%20details";
            response.sendRedirect(request.getContextPath() + "/?" + result);
        } catch (Exception ex) {
            response.sendRedirect(request.getContextPath() + "/?error=Registration%20could%20not%20be%20completed");
        }
    }
}
