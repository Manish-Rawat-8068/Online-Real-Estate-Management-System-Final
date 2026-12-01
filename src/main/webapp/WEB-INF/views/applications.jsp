<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,com.manishrawat.realestate.model.Application,com.manishrawat.realestate.model.User,com.manishrawat.realestate.util.Html" %>
<% User user = (User) session.getAttribute("user");
   List<Application> applications = (List<Application>) request.getAttribute("applications"); %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Rental applications · RealEstateMS</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/style.css">
</head>
<body>
<header class="nav">
    <div class="brand">RealEstateMS</div>
    <nav class="navlinks" aria-label="Main navigation">
        <a href="<%=request.getContextPath()%>/dashboard">Dashboard</a>
        <a href="<%=request.getContextPath()%>/property">Properties</a>
        <a href="<%=request.getContextPath()%>/application" aria-current="page">Applications</a>
        <a href="<%=request.getContextPath()%>/agreement">Agreements</a>
        <a href="<%=request.getContextPath()%>/messages">Messages</a>
        <a href="<%=request.getContextPath()%>/notifications">Notifications</a>
        <a href="<%=request.getContextPath()%>/profile">Profile</a>
        <% if ("ADMIN".equals(user.getRole())) { %><a href="<%=request.getContextPath()%>/admin">Admin</a><% } %>
        <a href="<%=request.getContextPath()%>/logout">Logout</a>
    </nav>
</header>
<main class="wrap">
    <section class="hero">
        <h1>Rental applications</h1>
        <p class="muted">Track tenant requests and update a listing's decision.</p>
    </section>
    <% if (request.getParameter("submitted") != null) { %><p class="badge approved" role="status">Your application was submitted.</p><% } %>
    <% if (request.getParameter("saved") != null) { %><p class="badge approved" role="status">Application status updated.</p><% } %>
    <section class="card tablewrap">
        <table class="table">
            <thead><tr><th>Property</th><th>Tenant</th><th>Message</th><th>Status</th><% if ("ADMIN".equals(user.getRole()) || "MANAGER".equals(user.getRole())) { %><th>Update</th><% } %></tr></thead>
            <tbody>
            <% if (applications != null && !applications.isEmpty()) { for (Application rentalApplication : applications) { %>
                <tr>
                    <td><%=Html.escape(rentalApplication.propertyTitle)%></td>
                    <td><%=Html.escape(rentalApplication.tenantName)%></td>
                    <td><%=Html.escape(rentalApplication.message)%></td>
                    <td><span class="badge <%= "APPROVED".equals(rentalApplication.status) ? "approved" : "PENDING".equals(rentalApplication.status) ? "pending" : "rejected" %>"><%=Html.escape(rentalApplication.status)%></span></td>
                    <% if ("ADMIN".equals(user.getRole()) || "MANAGER".equals(user.getRole())) { %>
                        <td>
                            <form method="post" action="<%=request.getContextPath()%>/application" class="actions">
                                <input type="hidden" name="id" value="<%=rentalApplication.id%>">
                                <select name="status" aria-label="Status for <%=Html.escape(rentalApplication.propertyTitle)%>">
                                    <% for (String status : List.of("PENDING", "APPROVED", "REJECTED")) { %>
                                        <option value="<%=status%>" <%=status.equals(rentalApplication.status) ? "selected" : ""%>><%=status%></option>
                                    <% } %>
                                </select>
                                <button class="btn" type="submit">Save</button>
                            </form>
                        </td>
                    <% } %>
                </tr>
            <% } } else { %>
                <tr><td colspan="5" class="muted">No rental applications yet.</td></tr>
            <% } %>
            </tbody>
        </table>
    </section>
</main>
<footer class="footer">Online Real Estate Management System</footer>
</body>
</html>
