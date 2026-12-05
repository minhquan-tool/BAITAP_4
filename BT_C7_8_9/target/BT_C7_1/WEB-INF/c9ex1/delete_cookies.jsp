<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Cookies deleted - Exercise 9-1</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main>
  <h1>Cookies</h1>
  <p>All persistent cookies have been removed from this browser.</p>
  <p class="nav-links">
    <a href="${pageContext.request.contextPath}/download?action=viewAlbums">View list of albums</a>
    <a href="${pageContext.request.contextPath}/download?action=viewCookies">View all cookies</a>
    <a href="${pageContext.request.contextPath}/">Back to Home</a>
  </p>
</main>
</body>
</html>
