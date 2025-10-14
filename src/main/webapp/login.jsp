<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html lang="ru">
<head>
  <meta charset="UTF-8"/>
  <title>Вход</title>
  <style>
    body{font-family:system-ui,Arial; max-width:600px;margin:30px auto;padding:0 12px;}
    .box{border:1px solid #ddd;padding:16px;border-radius:8px;background:#fafafa;}
    .error{color:#a00;margin-bottom:12px;}
    label{display:block;margin:8px 0 4px;}
    input[type="text"], input[type="password"]{width:100%;padding:8px;border:1px solid #ccc;border-radius:4px;}
    button{margin-top:12px;padding:8px 12px;border-radius:6px;}
  </style>
</head>
<body>
  <div class="box">
    <h2>Вход</h2>

    <% if (error != null) { %>
      <div class="error"><%= error %></div>
    <% } %>

    <form action="login" method="post">
      <label for="login">Логин</label>
      <input id="login" name="login" type="text" required autocomplete="username"/>

      <label for="password">Пароль</label>
      <input id="password" name="password" type="password" required autocomplete="current-password"/>

      <button type="submit">Войти</button>
    </form>

    <p>Нет аккаунта? <a href="register.jsp">Зарегистрироваться</a></p>
  </div>
</body>
</html>
