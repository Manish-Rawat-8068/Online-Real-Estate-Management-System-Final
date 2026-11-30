<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Online Real Estate Management System</title>
    <link rel="stylesheet" href="<%=request.getContextPath()%>/assets/style.css">
</head>
<body>
<main class="auth">
    <section class="hero">
        <h1>Online Real Estate Management System</h1>
        <p class="muted">Manage property listings, rental applications and tenant communication in one place.</p>
    </section>

    <% if (request.getParameter("registered") != null) { %>
        <p class="badge approved" role="status">Account created. You can sign in now.</p>
    <% } %>
    <% if (request.getParameter("error") != null) { %>
        <p class="badge rejected" role="alert">Sign-in or registration failed. Check the details and try again.</p>
    <% } %>

    <div class="authgrid">
        <section class="card">
            <h2>Sign in</h2>
            <p class="muted">Open your role-based workspace.</p>
            <form method="post" action="<%=request.getContextPath()%>/login">
                <label for="login-email">Email</label>
                <input id="login-email" name="email" type="email" maxlength="120" autocomplete="username" required>
                <label for="login-password">Password</label>
                <input id="login-password" name="password" type="password" autocomplete="current-password" required>
                <button class="btn" type="submit">Sign in</button>
            </form>
        </section>

        <section class="card">
            <h2>Create tenant account</h2>
            <p class="muted">Register to search and apply for approved listings.</p>
            <form method="post" action="<%=request.getContextPath()%>/register">
                <label for="register-name">Full name</label>
                <input id="register-name" name="name" maxlength="100" autocomplete="name" required>
                <label for="register-email">Email</label>
                <input id="register-email" name="email" type="email" maxlength="120" autocomplete="email" required>
                <label for="register-password">Password</label>
                <input id="register-password" name="password" type="password" minlength="8" maxlength="72" autocomplete="new-password" required>
                <label for="register-phone">Phone</label>
                <input id="register-phone" name="phone" type="tel" maxlength="30" autocomplete="tel">
                <button class="btn" type="submit">Create account</button>
            </form>
        </section>
    </div>
</main>
<footer class="footer">Online Real Estate Management System · Java Web Project</footer>
</body>
</html>
