<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,com.manishrawat.realestate.model.User,com.manishrawat.realestate.model.Property,com.manishrawat.realestate.util.Html" %>
<% List<User> users = (List<User>) request.getAttribute("users");
   List<Property> properties = (List<Property>) request.getAttribute("properties");
   List<String> logs = (List<String>) request.getAttribute("logs"); %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Admin workspace · RealEstateMS</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/style.css">
</head>
<body>
<header class="nav">
    <div class="brand">RealEstateMS</div>
    <nav class="navlinks" aria-label="Main navigation">
        <a href="<%=request.getContextPath()%>/dashboard">Dashboard</a>
        <a href="<%=request.getContextPath()%>/property">Properties</a>
        <a href="<%=request.getContextPath()%>/application">Applications</a>
        <a href="<%=request.getContextPath()%>/agreement">Agreements</a>
        <a href="<%=request.getContextPath()%>/notifications">Notifications</a>
        <a href="<%=request.getContextPath()%>/admin" aria-current="page">Admin</a>
        <a href="<%=request.getContextPath()%>/logout">Logout</a>
    </nav>
</header>
<main class="wrap">
    <section class="hero">
        <h1>Administration</h1>
        <p class="muted">Review new property listings and monitor account activity.</p>
    </section>
    <% if (request.getParameter("saved") != null) { %><p class="badge approved" role="status">Listing status updated.</p><% } %>

    <section class="card tablewrap">
        <h2>User accounts</h2>
        <table class="table">
            <thead><tr><th>Name</th><th>Email</th><th>Role</th></tr></thead>
            <tbody>
            <% if (users != null && !users.isEmpty()) { for (User user : users) { %>
                <tr><td><%=Html.escape(user.getName())%></td><td><%=Html.escape(user.getEmail())%></td><td><%=Html.escape(user.getRole())%></td></tr>
            <% } } else { %><tr><td colspan="3" class="muted">No user accounts found.</td></tr><% } %>
            </tbody>
        </table>
    </section>

    <section class="card tablewrap" style="margin-top:20px">
        <h2>Property review</h2>
        <table class="table">
            <thead><tr><th>Property</th><th>Rent</th><th>Status</th><th>Decision</th></tr></thead>
            <tbody>
            <% if (properties != null && !properties.isEmpty()) { for (Property property : properties) { %>
                <tr>
                    <td><%=Html.escape(property.getTitle())%></td>
                    <td>₹<%=Html.escape(property.getPrice())%></td>
                    <td><%=Html.escape(property.getStatus())%></td>
                    <td>
                        <% if ("PENDING".equals(property.getStatus())) { %>
                            <form method="post" action="<%=request.getContextPath()%>/admin" class="actions">
                                <input type="hidden" name="id" value="<%=property.getId()%>">
                                <button class="btn success" type="submit" name="status" value="APPROVED">Approve</button>
                                <button class="btn danger" type="submit" name="status" value="REJECTED">Reject</button>
                            </form>
                        <% } else { %><span class="muted">Reviewed</span><% } %>
                    </td>
                </tr>
            <% } } else { %><tr><td colspan="4" class="muted">No listings to review.</td></tr><% } %>
            </tbody>
        </table>
    </section>

    <section class="card" style="margin-top:20px">
        <h2>Recent activity</h2>
        <% if (logs != null && !logs.isEmpty()) { %>
            <ul><% for (String log : logs) { %><li><%=Html.escape(log)%></li><% } %></ul>
        <% } else { %><p class="muted">No recent activity is recorded.</p><% } %>
    </section>
</main>
<footer class="footer">Online Real Estate Management System</footer>
</body>
</html>
