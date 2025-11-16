
<%-- 
    Document   : DetailMovieView
    Created on : Oct 19, 2025, 3:01:00 PM
    Author     : macbook
--%>
<%@ page contentType="text/html" pageEncoding="UTF-8" 
         import="model.Member, model.Genre, model.Actor, model.Format, model.Movie, java.util.ArrayList, java.text.SimpleDateFormat, java.util.Date" %>
<%
    Movie movie = (Movie) request.getAttribute("movie");
    Member cus = (Member) session.getAttribute("user");

    if (movie == null) {
%>
    <p>Không tìm thấy phim. <a href="<%=request.getContextPath()%>/MovieServlet">Quay lại</a></p>
<%
        return; 
    }
    String genres = "";
    if (movie.getGenres() != null && !movie.getGenres().isEmpty()) {
        ArrayList<String> genreNames = new ArrayList<>();
        for (Genre g : movie.getGenres()) {
            genreNames.add(g.getName());
        }
        genres = String.join(", ", genreNames);
    }
    String actors = "";
    if (movie.getActors() != null && !movie.getActors().isEmpty()) {
        ArrayList<String> actorNames = new ArrayList<>();
        for (Actor a : movie.getActors()) {
            actorNames.add(a.getName());
        }
        actors = String.join(", ", actorNames);
    }
    ArrayList<String> fNames = new ArrayList<>();
    if (movie.getFormats() != null && !movie.getFormats().isEmpty()) {      
        for (Format a : movie.getFormats()) {
            fNames.add(a.getName());
        }
    }

    String durText = movie.getDuration() + " phút";

    String formattedDate = movie.getReleaseDate();
    try {
        SimpleDateFormat dbFormat = new SimpleDateFormat("yyyy-MM-dd");
        SimpleDateFormat displayFormat = new SimpleDateFormat("dd-MM-yyyy");
        Date date = dbFormat.parse(movie.getReleaseDate());
        formattedDate = displayFormat.format(date);
    } catch (Exception e) {}
    
    String ratedText;
    try {
        String age = movie.getAgeCensor();
        if("0".equals(age)) {
            ratedText = "P - Phim được phép phổ biến đến người xem ở mọi độ tuổi.";
        } else {
            ratedText = "T" + age + " - Phim được phổ biến đến người xem từ đủ " + age + " tuổi trở lên (" + age + "+)";
        }
    } catch (Exception e) {
        ratedText = "Đang cập nhật";
    }

%>

<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Chi tiết: <%= movie.getTitle() %></title>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" href="<%=request.getContextPath()%>/CustomerView/detailmovieview.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>

  <header class="topbar">
    <div class="left-controls">
        <a class="btn-ghost" href="<%= request.getContextPath() %>/MovieServlet"> Quay lại</a>
        <span class="sep">|</span>
        <h1 class="brand">CH Cinema</h1>
    </div>
    <div class="right">
      <% if (cus != null) { %>
        Xin chào, <strong><%= cus.getName() %></strong>
        <span class="sep">|</span>
        <a class="btn-ghost" href="<%= request.getContextPath() %>/logout.jsp">Đăng xuất</a>
      <% } %>
    </div>
  </header>

  <main class="container">
      
    <div class="content-card">
    
        <div class="section-header">
          <h2>Nội Dung Phim</h2>
        </div>

        <div class="movie-details">
          <h1 class="movie-title"><%= movie.getTitle() %></h1>

          <div class="info-grid">
            <div class="info-label">Đạo diễn:</div>
            <div class="info-value"><%= movie.getDirector() %></div>        

            <div class="info-label">Diễn viên:</div>
            <div class="info-value"><%= actors %></div>

            <div class="info-label">Thể loại:</div>
            <div class="info-value"><%= genres %></div>

            <div class="info-label">Thời lượng:</div>
            <div class="info-value"><%= durText %></div>

            <div class="info-label">Khởi chiếu:</div>
            <div class="info-value"><%= formattedDate %></div>

            <div class="info-label">Ngôn ngữ:</div>
            <div class="info-value"><%= movie.getLanguage() %></div>

            <div class="info-label">Rated:</div>
            <div class="info-value"><%= ratedText %></div>
          </div>

          <div class="formats">
            <% 
            if (movie.getFormats() != null && !movie.getFormats().isEmpty()) {
                for (Format f : movie.getFormats()) {
                    if (!"Regular".equalsIgnoreCase(f.getName())) {
                        String formatClass = "format-" + f.getName().toLowerCase();
                        out.print("<span class='badge " + formatClass + "'>" + f.getName() + "</span> ");
                    }
                }
            }
            %>
          </div>

          <div class="actions">
            <button class="btn-disabled" disabled>Đặt vé</button>
          </div>
        </div>

        <div class="movie-description">
          <p><%= movie.getDescription() %></p>
        </div>
    </div>
  </main>
</body>
</html>
