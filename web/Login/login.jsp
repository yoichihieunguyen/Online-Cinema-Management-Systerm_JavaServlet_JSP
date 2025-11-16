 <%-- 
    Document   : login
    Created on : Oct 17, 2025, 11:39:34 AM
    Author     : macbook
--%>

<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1" />
  <title>Login</title>
  <link rel="stylesheet" href="<%= request.getContextPath() %>/Login/login.css"/>
  <style>
    .error-msg {
      display: none;
      color: #c00;
      background: rgba(255,230,230,0.95);
      border: 1px solid #f2c2c2;
      padding: 8px 12px;
      border-radius: 4px;
      margin: 10px 0;
      font-weight: 500;
    }
  </style>
</head>
<body>
  <div class="login-wrap">
    <div class="login-card">
      <h1 class="title">Đăng nhập</h1>
      <%
        String serverError = (String) request.getAttribute("errorMessage");
        if (serverError == null) {
          serverError = request.getParameter("errorMessage");
        }
      %>

      <form id="loginForm" action="${pageContext.request.contextPath}/LoginServlet" method="post">
        <div class="form-group">
          <label for="username">Tài khoản</label>
          <input id="username" class="input" type="text" name="username" required />
        </div>

        <div class="form-group">
          <label for="password">Mật khẩu</label>
          <input id="password" class="input" type="password" name="password" required />
        </div>

        <button class="btn" type="submit">Đăng nhập</button>
      </form>
      <div id="errorMsg" class="error-msg"><%= (serverError != null ? serverError : "") %></div>

      <div class="actions">
        <a class="link" href="<%= request.getContextPath() %>/index.html">Quay lại</a>
      </div>
    </div>
  </div>

  <script>
    (function(){
      var form = document.getElementById('loginForm');
      var pwd = document.getElementById('password');
      var errEl = document.getElementById('errorMsg');

      if (errEl && errEl.textContent.trim() !== '') {
        errEl.style.display = 'block';
      }

      function showError(msg) {
        errEl.textContent = msg;
        errEl.style.display = 'block';
      }

      form.addEventListener('submit', function(e){
        if (!pwd.value || pwd.value.trim() === '') {
          e.preventDefault();
          showError('Hãy điền mật khẩu');
          pwd.focus();
        } else {
          errEl.style.display = 'none';
        }
      });
    })();
  </script>
</body>
</html>

