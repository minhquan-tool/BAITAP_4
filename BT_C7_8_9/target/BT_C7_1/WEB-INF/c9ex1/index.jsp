<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>List of albums - Exercise 9-1</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main>
  <h1>List of albums</h1>
  <c:if test="${not empty error}">
    <p role="alert" class="error"><c:out value="${error}"/></p>
  </c:if>
  <c:if test="${cookie.firstNameCookie.value != null}">
    <p>Welcome back, <c:out value="${not empty welcomeName ? welcomeName : cookie.firstNameCookie.value}"/></p>
  </c:if>
  <ul class="album-list">
    <li><a href="${pageContext.request.contextPath}/download?action=checkUser&amp;productCode=8601">86 (the band) - True Life Songs and Pictures</a></li>
    <li><a href="${pageContext.request.contextPath}/download?action=checkUser&amp;productCode=pf01">Paddlefoot - The First CD</a></li>
    <li><a href="${pageContext.request.contextPath}/download?action=checkUser&amp;productCode=pf02">Paddlefoot - The Second CD</a></li>
    <li><a href="${pageContext.request.contextPath}/download?action=checkUser&amp;productCode=jr01">Joe Rut - Genuine Wood Grained Finish</a></li>
  </ul>
  <p class="nav-links">
    <a href="${pageContext.request.contextPath}/download?action=viewCookies">View all cookies</a>
    <a href="${pageContext.request.contextPath}/">Back to Home</a>
  </p>
</main>
</body>
</html>
