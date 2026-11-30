<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List,com.manishrawat.realestate.model.Property,com.manishrawat.realestate.model.User,com.manishrawat.realestate.util.Html" %>
<% User user = (User) session.getAttribute("user");
   List<Property> listings = (List<Property>) request.getAttribute("properties");
   List<Property> myListings = (List<Property>) request.getAttribute("myProperties"); %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Properties · RealEstateMS</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/style.css">
</head>
<body>
<header class="nav">
    <div class="brand">RealEstateMS</div>
    <nav class="navlinks" aria-label="Main navigation">
        <a href="<%=request.getContextPath()%>/dashboard">Dashboard</a>
        <a href="<%=request.getContextPath()%>/property" aria-current="page">Properties</a>
        <a href="<%=request.getContextPath()%>/application">Applications</a>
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
        <h1>Property search and management</h1>
        <p class="muted">Managers submit listings for review. Approved properties appear in tenant search.</p>
    </section>

    <% if (request.getParameter("submitted") != null) { %>
        <p class="badge approved" role="status">Your request was submitted.</p>
    <% } %>

    <section class="card">
        <h2>Find a property</h2>
        <form method="get" action="<%=request.getContextPath()%>/property" class="formgrid">
            <div>
                <label for="city">City</label>
                <input id="city" name="city" maxlength="80" value="<%=Html.escape(request.getParameter("city"))%>" placeholder="Enter a city">
            </div>
            <div>
                <label for="type">Property type</label>
                <select id="type" name="type">
                    <option value="">All types</option>
                    <% for (String type : List.of("Apartment", "House", "Villa")) { %>
                        <option value="<%=type%>" <%=type.equals(request.getParameter("type")) ? "selected" : ""%>><%=type%></option>
                    <% } %>
                </select>
            </div>
            <div><button class="btn" type="submit">Search approved listings</button></div>
        </form>
    </section>

    <h2>Available properties</h2>
    <section class="grid" aria-label="Property results">
        <% if (listings != null && !listings.isEmpty()) { for (Property property : listings) { %>
            <article class="card">
                <span class="badge approved">APPROVED</span>
                <h3><%=Html.escape(property.getTitle())%></h3>
                <p><strong>₹<%=Html.escape(property.getPrice())%></strong> · <%=Html.escape(property.getPropertyType())%> · <%=property.getBedrooms()%> bedrooms</p>
                <p class="muted"><%=Html.escape(property.getAddress())%>, <%=Html.escape(property.getCity())%></p>
                <p><%=Html.escape(property.getDescription())%></p>
                <% if ("TENANT".equals(user.getRole())) { %>
                    <form method="post" action="<%=request.getContextPath()%>/application">
                        <input type="hidden" name="action" value="apply">
                        <input type="hidden" name="propertyId" value="<%=property.getId()%>">
                        <label for="message-<%=property.getId()%>">Application message</label>
                        <textarea id="message-<%=property.getId()%>" name="message" maxlength="2000" required></textarea>
                        <button class="btn" type="submit">Apply to rent</button>
                    </form>
                <% } %>
            </article>
        <% } } else { %>
            <p class="muted">No approved properties match these filters.</p>
        <% } %>
    </section>

    <% if ("MANAGER".equals(user.getRole())) { %>
        <section class="card" style="margin-top:24px">
            <h2>My listings</h2>
            <div class="tablewrap">
                <table class="table">
                    <thead><tr><th>Property</th><th>City</th><th>Monthly rent</th><th>Status</th></tr></thead>
                    <tbody>
                    <% if (myListings != null && !myListings.isEmpty()) { for (Property property : myListings) { %>
                        <tr><td><%=Html.escape(property.getTitle())%></td><td><%=Html.escape(property.getCity())%></td><td>₹<%=Html.escape(property.getPrice())%></td><td><%=Html.escape(property.getStatus())%></td></tr>
                    <% } } else { %><tr><td colspan="4" class="muted">You have not submitted a listing yet.</td></tr><% } %>
                    </tbody>
                </table>
            </div>
        </section>

        <section class="card" style="margin-top:20px">
            <h2>Submit a listing</h2>
            <p class="muted">New listings remain pending until an admin reviews them.</p>
            <form method="post" action="<%=request.getContextPath()%>/property">
                <div class="formgrid">
                    <div><label for="title">Title</label><input id="title" name="title" maxlength="150" required></div>
                    <div><label for="city-new">City</label><input id="city-new" name="city" maxlength="80" required></div>
                    <div><label for="address">Address</label><input id="address" name="address" maxlength="255" required></div>
                    <div><label for="price">Monthly rent (₹)</label><input id="price" name="price" type="number" min="1" step="0.01" required></div>
                    <div><label for="new-type">Type</label><select id="new-type" name="type"><option>Apartment</option><option>House</option><option>Villa</option></select></div>
                    <div><label for="bedrooms">Bedrooms</label><input id="bedrooms" name="bedrooms" type="number" min="0" max="100" value="0" required></div>
                </div>
                <label for="description">Description</label>
                <textarea id="description" name="description" maxlength="2000"></textarea>
                <button class="btn" type="submit">Submit for approval</button>
            </form>
        </section>
    <% } %>
</main>
<footer class="footer">Online Real Estate Management System</footer>
</body>
</html>
