<%-- 
    Document   : home
    Created on : Oct 17, 2025, 10:07:19 PM
    Author     : macbook
--%>

<%@page import="model.Member"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Member cus = (Member)session.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Home</title>
</head>
<body>
    <h2>Welcome, <%= cus.getRole() %>!</h2>
    <a href="logout.jsp">Logout</a>
</body>
</html>
