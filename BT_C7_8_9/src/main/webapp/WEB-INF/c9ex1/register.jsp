<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Download registration - Exercise 9-1</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main>
  <h1>Download registration</h1>
  <p>To register for our downloads, enter your name and email address below. Then, click on the Register button.</p>
  <c:if test="${not empty error}">
    <p role="alert" class="error"><c:out value="${error}"/></p>
  </c:if>
  <form class="form-stack" action="${pageContext.request.contextPath}/download" method="post">
    <input type="hidden" name="action" value="registerUser">
    <div class="field">
      <label for="reg-email">Email</label>
      <input id="reg-email" type="email" name="email" autocomplete="email" autocorrect="off" autocapitalize="none" spellcheck="false" required value="<c:out value='${user.email}'/>">
    </div>
    <div class="field">
      <label for="reg-firstName">First Name</label>
      <input id="reg-firstName" type="text" name="firstName" autocomplete="given-name" required value="<c:out value='${user.firstName}'/>">
    </div>
    <div class="field">
      <label for="reg-lastName">Last Name</label>
      <input id="reg-lastName" type="text" name="lastName" autocomplete="family-name" required value="<c:out value='${user.lastName}'/>">
    </div>
    <button type="submit">Register</button>
  </form>
  <p class="nav-links">
    <a href="${pageContext.request.contextPath}/download?action=viewAlbums">View list of albums</a>
    <a href="${pageContext.request.contextPath}/">Back to Home</a>
  </p>
</main>
</body>
</html>
