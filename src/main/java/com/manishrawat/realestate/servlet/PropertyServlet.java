package com.manishrawat.realestate.servlet;

import com.manishrawat.realestate.model.Property;
import com.manishrawat.realestate.model.User;
import com.manishrawat.realestate.service.PropertyService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Set;

@WebServlet("/property")
public class PropertyServlet extends HttpServlet {
    private static final Set<String> PROPERTY_TYPES = Set.of("Apartment", "House", "Villa");
    private final PropertyService properties = new PropertyService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            User user = (User) request.getSession().getAttribute("user");
            String city = request.getParameter("city");
            String type = request.getParameter("type");
            request.setAttribute("properties", properties.search(city == null ? "" : city.trim(),
                    type == null ? "" : type.trim()));
            if ("MANAGER".equals(user.getRole())) {
                request.setAttribute("myProperties", properties.manager(user.getId()));
            }
            request.getRequestDispatcher("/WEB-INF/views/properties.jsp").forward(request, response);
        } catch (Exception ex) {
            throw new ServletException("Unable to load properties.", ex);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User user = (User) request.getSession().getAttribute("user");
        if (!"MANAGER".equals(user.getRole())) {
            response.sendError(HttpServletResponse.SC_FORBIDDEN);
            return;
        }

        try {
            String title = request.getParameter("title");
            String address = request.getParameter("address");
            String city = request.getParameter("city");
            String type = request.getParameter("type");
            String description = request.getParameter("description");
            BigDecimal price = new BigDecimal(request.getParameter("price"));
            int bedrooms = Integer.parseInt(request.getParameter("bedrooms"));

            if (blankOrLong(title, 150) || blankOrLong(address, 255) || blankOrLong(city, 80)
                    || price.signum() <= 0 || !PROPERTY_TYPES.contains(type)
                    || bedrooms < 0 || bedrooms > 100 || (description != null && description.length() > 2_000)) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Check the property details and try again.");
                return;
            }

            Property property = new Property();
            property.setManagerId(user.getId());
            property.setTitle(title.trim());
            property.setAddress(address.trim());
            property.setCity(city.trim());
            property.setPrice(price);
            property.setPropertyType(type);
            property.setBedrooms(bedrooms);
            property.setDescription(description == null ? "" : description.trim());
            properties.create(property);
            response.sendRedirect(request.getContextPath() + "/property?submitted=1");
        } catch (NumberFormatException | NullPointerException ex) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Enter a valid rent and bedroom count.");
        } catch (Exception ex) {
            throw new IOException("Unable to create the property listing.", ex);
        }
    }

    private boolean blankOrLong(String value, int maxLength) {
        return value == null || value.isBlank() || value.length() > maxLength;
    }
}
