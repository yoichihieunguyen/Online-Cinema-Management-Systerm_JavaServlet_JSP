<%-- 
    Document   : StatisticMenuView
    Created on : Oct 19, 2025, 6:22:52 PM
    Author     : macbook
--%>

<%@page import="model.Member"%>
<%@page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
  Member ms = (Member) request.getAttribute("ms");
  if (ms == null) ms = (Member) session.getAttribute("user");
  if (ms == null) { 
    response.sendRedirect(request.getContextPath()+"/login.jsp"); 
    return; 
  }
  String ctx = request.getContextPath();
%>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <title>Menu Thống kê</title>
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <link rel="stylesheet" href="<%=ctx%>/MSView/statisticmenuview.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>

    <header class="header">
        <div class="container">
            <a href="#" class="logo">CH Cinema</a>
            
            <div class="user-info">
                <span>Xin chào Quản lý, <strong><%= ms.getName() %></strong></span>
                <span class="sep">|</span>
                <a class="btn-back" href="<%=ctx%>/MSView/ManagementHomeView.jsp">Quay lại</a>
            </div>
        </div>
    </header>

    <main class="hero">
        <div class="content-wrapper">
            
            <nav class="button-nav">
                <a class="btn" href="<%=ctx%>/CustomerStatServlet?category=customer&type=byRevenue">
                    Thống kê Khách hàng theo Doanh thu
                </a>
                <a class="btn" href="#">
                    Thống kê Phim
                </a>
                <a class="btn" href="#">
                    Thống kê Doanh thu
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
