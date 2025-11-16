<%-- 
    Document   : ManagementHomeView
    Created on : Oct 19, 2025, 6:00:24 PM
    Author     : macbook
--%>

<%@page import="model.Member"%>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
    String ctx = request.getContextPath();
    Member ms = (Member) session.getAttribute("user");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Management Home</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="<%=ctx%>/MSView/mhview.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>

    <header class="header">
        <div class="container">
            <a href="#" class="logo">CH Cinema</a>
            
            <div class="user-info">
                <span>Xin chào Quản lý, <strong><%= ms.getName() %></strong></span>
                <span class="sep">|</span>
                <a class="logout-link" href="<%=ctx%>/logout.jsp">Đăng xuất</a>
            </div>
        </div>
    </header>

    <main class="hero">
        <div class="content-wrapper">
            
            <nav class="button-nav">
                <a class="btn" href="<%=ctx%>/MSView/StatisticMenuView.jsp">
                    Xem Thống kê
                </a>
                <a class="btn" href="#">
                    Quản lý Suất chiếu
                </a>
                <a class="btn" href="#">
                    Quản lý Phim/Phòng
                </a>
            </nav>

            <div class="image-container">
                <img src="<%=ctx%>/Zimage/cinematheme.jpg" alt="Khán giả rạp chiếu phim">
            </div>

        </div>
    </main>

    <footer class="footer">
        <div class="container">
            <span>© 2025 CHCinema. All rights reserved.</span>
            <div class="lang">
                <span>EN</span> | <span>VI</span>
            </div>
        </div>
    </footer>

</body>
</html>