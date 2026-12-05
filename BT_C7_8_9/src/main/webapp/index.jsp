<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!doctype html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Bài tập Java Web - Chương 7, 8 &amp; 9</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/styles/main.css">
</head>
<body>
<main>
  <h1>Bài tập Java Web (Chương 7, 8 &amp; 9)</h1>
  <p>Chọn bài tập bạn muốn mở:</p>
  <ul class="card-list">
    <li>
      <a class="card" href="${pageContext.request.contextPath}/emailList">
        <span>
          <span class="card-title">Chapter 8 - Exercise 1: Email List</span>
          <span class="card-desc">Đăng ký Email List bằng Expression Language (EL) và các scope</span>
        </span>
        <span class="badge">Mở</span>
      </a>
    </li>
    <li>
      <a class="card" href="${pageContext.request.contextPath}/download">
        <span>
          <span class="card-title">Chapter 9 - Exercise 1: Music Download</span>
          <span class="card-desc">Danh sách album, đăng ký tải nhạc bằng JSTL và Cookies</span>
        </span>
        <span class="badge">Mở</span>
      </a>
    </li>
    <li>
      <a class="card" href="${pageContext.request.contextPath}/loadProducts">
        <span>
          <span class="card-title">Chapter 9 - Exercise 2: CD Shopping Cart</span>
          <span class="card-desc">Nạp danh sách CD từ products.txt qua /loadProducts, giỏ hàng và thanh toán bằng JSTL</span>
        </span>
        <span class="badge">Mở</span>
      </a>
    </li>
  </ul>
</main>
</body>
</html>
