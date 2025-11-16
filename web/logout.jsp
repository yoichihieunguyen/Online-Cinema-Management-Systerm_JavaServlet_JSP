<%-- 
    Document   : logout
    Created on : Oct 17, 2025, 10:07:45 PM
    Author     : macbook
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    session.invalidate();
    response.sendRedirect("Login/login.jsp");
%>s
