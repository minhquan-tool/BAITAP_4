<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Join our email list - Exercise 8-1</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main>
  <h1>Join our email list</h1>
  <p>To join our email list, enter your name and email address below.</p>
  <c:if test="${not empty error}">
    <p role="alert" class="error"><c:out value="${error}"/></p>
  </c:if>
  <form class="form-stack" action="${pageContext.request.contextPath}/emailList" method="post">
    <input type="hidden" name="action" value="add">
    <div class="field">
      <label for="email">Email</label>
      <input id="email" type="email" name="email" autocomplete="email" autocorrect="off" autocapitalize="none" spellcheck="false" required value="<c:out value='${user.email}'/>">
    </div>
    <div class="field">
      <label for="firstName">First Name</label>
      <input id="firstName" type="text" name="firstName" autocomplete="given-name" required value="<c:out value='${user.firstName}'/>">
    </div>
    <div class="field">
      <label for="lastName">Last Name</label>
      <input id="lastName" type="text" name="lastName" autocomplete="family-name" required value="<c:out value='${user.lastName}'/>">
    </div>
    <button type="submit">Join Now</button>
  </form>
  <p class="nav-links"><a href="${pageContext.request.contextPath}/">Back to Home</a></p>
</main>
</body>
</html>
