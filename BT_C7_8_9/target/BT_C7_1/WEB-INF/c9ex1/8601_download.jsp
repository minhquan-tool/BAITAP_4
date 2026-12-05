<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!doctype html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Downloads: 86 (the band) - Exercise 9-1</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main>
  <h1>Downloads</h1>
  <h2>86 (the band) - True Life Songs and Pictures</h2>
  <div class="table-scroll" tabindex="0" role="region" aria-label="Album tracks">
    <table>
      <thead>
        <tr>
          <th scope="col">Song title</th>
          <th scope="col">Audio Format</th>
        </tr>
      </thead>
      <tbody>
        <tr>
          <td>You Are a Star</td>
          <td><a href="/musicStore/sound/<c:out value='${productCode}'/>/star.mp3">MP3</a></td>
        </tr>
        <tr>
          <td>Don't Make No Difference</td>
          <td><a href="/musicStore/sound/<c:out value='${productCode}'/>/no_difference.mp3">MP3</a></td>
        </tr>
      </tbody>
    </table>
  </div>
  <p class="nav-links">
    <a href="${pageContext.request.contextPath}/download?action=viewAlbums">View list of albums</a>
    <a href="${pageContext.request.contextPath}/download?action=viewCookies">View all cookies</a>
    <a href="${pageContext.request.contextPath}/">Back to Home</a>
  </p>
</main>
</body>
</html>
