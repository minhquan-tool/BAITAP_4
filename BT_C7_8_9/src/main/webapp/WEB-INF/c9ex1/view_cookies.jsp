<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Cookies - Exercise 9-1</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main>
  <h1>Cookies</h1>
  <p>Here's a table with all of the cookies that this browser is sending to the current server.</p>
  <div class="table-scroll" tabindex="0" role="region" aria-label="Browser cookies">
    <table>
      <thead>
        <tr>
          <th scope="col">Name</th>
          <th scope="col">Value</th>
        </tr>
      </thead>
      <tbody>
        <c:forEach var="entry" items="${cookie}">
          <tr>
            <td><c:out value="${entry.value.name}"/></td>
            <td><c:out value="${entry.value.value}"/></td>
          </tr>
        </c:forEach>
      </tbody>
    </table>
  </div>
  <p class="nav-links">
    <a href="${pageContext.request.contextPath}/download?action=viewAlbums">View list of albums</a>
    <a href="${pageContext.request.contextPath}/download?action=deleteCookies">Delete all persistent cookies</a>
    <a href="${pageContext.request.contextPath}/">Back to Home</a>
  </p>
</main>
</body>
</html>
