<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.text.SimpleDateFormat,java.util.Date,java.io.File,java.net.URLEncoder" %>
<%
  String path = (String) request.getAttribute("path");
  Date generatedAt = (Date) request.getAttribute("generatedAt");
  File[] files = (File[]) request.getAttribute("files");

  SimpleDateFormat fmt = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");

  File current = new File(path);
  File parent = current.getParentFile();
%>
<!DOCTYPE html>
<html>
<head>
  <meta charset="UTF-8"/>
  <title>Файловый браузер</title>
  <style>
    table {
      border-collapse: collapse;
      width: 100%;
    }
    th, td {
      border: 1px solid #ccc;
      padding: 6px 10px;
      text-align: left;
    }
    th {
      background-color: #f0f0f0;
    }
  </style>
</head>
<body>
  <div>Сгенерировано: <%= fmt.format(generatedAt) %></div>
  <form action="logout" method="get">
        <button type="submit">Выход</button>
  </form>
  <h1>Текущий путь: <%= path %></h1>
  <% if (parent != null) {
       String encodedParent = URLEncoder.encode(parent.getAbsolutePath(), "UTF-8");
  %>
      <p>⬆ <a href="filebrowser?path=<%= encodedParent %>">Вверх</a></p>
  <% } %>

  <table>
    <tr>
      <th>Файл</th>
      <th>Размер</th>
      <th>Дата изменения</th>
    </tr>
    <%
        if (files != null) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss");
            for (File f : files) {
                String encoded = URLEncoder.encode(f.getAbsolutePath(), "UTF-8");
                String lastModified = sdf.format(f.lastModified());
                String size = f.isDirectory() ? "—" : (f.length() / 1024) + " KB";
    %>
        <tr>
          <td>
              <% if (f.isDirectory()) { %>
                  📂 <a href="filebrowser?path=<%= encoded %>"><%= f.getName() %></a>
              <% } else { %>
                  📄 <a href="download?path=<%= encoded %>"><%= f.getName() %></a>
              <% } %>
          </td>
          <td><%= size %></td>
          <td><%= lastModified %></td>
        </tr>
    <%      }
        }
    %>
  </table>
</body>
</html>
