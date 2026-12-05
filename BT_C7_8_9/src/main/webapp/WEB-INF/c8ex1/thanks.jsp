<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Thanks for joining - Exercise 8-1</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main>
  <h1>Thanks for joining our email list</h1>
  <p>Here is the information that you entered:</p>
  <dl class="summary-list">
    <dt>Email:</dt>
    <dd><c:out value="${requestScope.user.email}"/></dd>
    <dt>First Name:</dt>
    <dd><c:out value="${requestScope.user.firstName}"/></dd>
    <dt>Last Name:</dt>
    <dd><c:out value="${requestScope.user.lastName}"/></dd>
  </dl>
  <p>This email address was added to our list on <c:out value="${requestScope.currentDate}"/>.</p>
  <p>
    The first address on our list is <c:out value="${sessionScope.users[0].email}"/><br>
    The second address on our list is <c:out value="${sessionScope.users[1].email}"/>
  </p>
  <p>For customer service, contact <c:out value="${initParam.custServEmail}"/>.</p>
  <form action="${pageContext.request.contextPath}/emailList" method="get">
    <input type="hidden" name="action" value="join">
    <button type="submit">Return</button>
  </form>
  <p class="nav-links"><a href="${pageContext.request.contextPath}/">Back to Home</a></p>
</main>
</body>
</html>
