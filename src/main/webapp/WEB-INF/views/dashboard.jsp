<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="com.manishrawat.realestate.model.User,com.manishrawat.realestate.util.Html" %>
<% User user = (User) request.getAttribute("user"); %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Dashboard · RealEstateMS</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/style.css">
</head>
<body>
<header class="nav">
    <div class="brand">RealEstateMS</div>
    <nav class="navlinks" aria-label="Main navigation">
        <a href="<%=request.getContextPath()%>/dashboard" aria-current="page">Dashboard</a>
        <a href="<%=request.getContextPath()%>/property">Properties</a>
        <a href="<%=request.getContextPath()%>/application">Applications</a>
        <a href="<%=request.getContextPath()%>/agreement">Agreements</a>
        <a href="<%=request.getContextPath()%>/messages">Messages</a>
        <a href="<%=request.getContextPath()%>/notifications">Notifications</a>
        <a href="<%=request.getContextPath()%>/profile">Profile</a>
        <% if ("ADMIN".equals(user.getRole())) { %>
            <a href="<%=request.getContextPath()%>/admin">Admin</a>
        <% } %>
        <a href="<%=request.getContextPath()%>/logout">Logout</a>
    </nav>
</header>

<main class="wrap">
    <section class="hero">
        <h1><%=Html.escape(user.getDashboard())%></h1>
        <p class="muted">Welcome, <strong><%=Html.escape(user.getName())%></strong> · <%=Html.escape(user.getRole())%></p>
    </section>

    <section class="grid" aria-label="Project modules">
        <article class="card">
            <h2>Properties</h2>
            <p class="muted">Browse approved listings or manage properties available to your role.</p>
            <a class="btn" href="<%=request.getContextPath()%>/property">Open properties</a>
        </article>
        <article class="card">
            <h2>Applications</h2>
            <p class="muted">Submit a rental request or review applications for a listing.</p>
            <a class="btn" href="<%=request.getContextPath()%>/application">Open applications</a>
        </article>
        <article class="card">
            <h2>Agreements</h2>
            <p class="muted">View rental terms or manage agreements for approved applications.</p>
            <a class="btn" href="<%=request.getContextPath()%>/agreement">Open agreements</a>
        </article>
        <article class="card">
            <h2>Messages</h2>
            <p class="muted">Contact tenants or managers linked to a rental workflow.</p>
            <a class="btn" href="<%=request.getContextPath()%>/messages">Open messages</a>
        </article>
        <article class="card">
            <h2>Notifications</h2>
            <p class="muted">Review updates about applications and account activity.</p>
            <a class="btn secondary" href="<%=request.getContextPath()%>/notifications">View notifications</a>
        </article>
        <article class="card">
            <h2>Profile</h2>
            <p class="muted">Keep your account name and contact details up to date.</p>
            <a class="btn secondary" href="<%=request.getContextPath()%>/profile">Edit profile</a>
        </article>
    </section>
</main>
<footer class="footer">Online Real Estate Management System</footer>
</body>
</html>
