<%-- 
    Document   : CusHomeView
    Created on : Oct 18, 2025, 10:57:23 AM
    Author     : macbook
--%>
<%@ page contentType="text/html" pageEncoding="UTF-8" 
         import="model.Genre, model.Format, java.util.ArrayList, model.Movie, model.Member, java.text.SimpleDateFormat, java.util.Date" %>
<%
    Member cus = (Member)session.getAttribute("user");
    if (cus == null) {
        response.sendRedirect(request.getContextPath() + "/index.jsp");
        return;
    }

    @SuppressWarnings("unchecked")
    ArrayList<Movie> movies = (ArrayList<Movie>) request.getAttribute("movies");
    String key = (String) request.getAttribute("key");
    if (key == null) key = "";
    
    SimpleDateFormat dbFormat = new SimpleDateFormat("yyyy-MM-dd");
    SimpleDateFormat displayFormat = new SimpleDateFormat("dd-MM-yyyy");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Trang chủ</title>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/CustomerView/cushomeview.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>
  <header class="topbar">
    <h1 class="brand">CH Cinema</h1>
    <div class="right">
      Xin chào, <strong><%= cus.getName() %></strong>
      <span class="sep">|</span>
      <a class="btn-ghost" href="<%= request.getContextPath() %>/logout.jsp">Đăng xuất</a>
    </div>
  </header>

  <form class="toolbar" action="<%=request.getContextPath()%>/MovieServlet" method="get">
    <input class="input" type="text" name="key" placeholder="Nhập tên phim..." value="<%= key %>">
    <button class="btn" type="submit">Tìm kiếm</button>
    <a class="btn-ghost" href="<%=request.getContextPath()%>/MovieServlet">Xóa</a>
  </form>

  <main class="container">
    <div class="section-head">
      <h2>Phim đang chiếu</h2>
    </div>

    <% if (movies.isEmpty()) { %>
      <div class="empty">Không có phim phù hợp.</div>
    <% } else { %>
      <div class="card-list">
        <% for (Movie m : movies) { %>
          <a class="card" href="<%=request.getContextPath()%>/MovieServlet?action=detail&id=<%= m.getId() %>">
            
            <div class="card-body">
              <h3 class="card-title"><%= m.getTitle() %></h3>
              
              <div class="movie-info">
                
                <div class="info-line">
                  <strong>Thể loại:</strong>
                  <% 
                  if (m.getGenres() != null && !m.getGenres().isEmpty()) {
                      ArrayList<String> genreNames = new ArrayList<>();
                      for (Genre g : m.getGenres()) {
                          genreNames.add(g.getName());
                      }
                      out.print(String.join(", ", genreNames));
                  } else {
                      out.print("");
                  }
                  %>
                </div>

                <div class="info-line">
                  <%
                    int durationInMinutes = m.getDuration(); 
                    String durText = durationInMinutes + " phút";
                  %>
                  <strong>Thời lượng:</strong> <%= durText %>
                </div>

                <div class="info-line">
                  <% 
                  String formattedDate = m.getReleaseDate();
                  try {
                      Date date = dbFormat.parse(m.getReleaseDate());
                      formattedDate = displayFormat.format(date);
                  } catch (Exception e) {} 
                  %>
                  <strong>Khởi chiếu:</strong> <%= formattedDate %>
                </div>
                
                </div>
              
              </div>
          </a>
        <% } %>
      </div>
    <% } %>
  </main>
</body>
</html>
