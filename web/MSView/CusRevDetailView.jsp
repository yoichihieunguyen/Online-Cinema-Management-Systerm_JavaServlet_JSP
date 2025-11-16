<%-- 
    Document   : CusRevDetailView
    Created on : Oct 20, 2025, 12:41:58 AM
    Author     : macbook
--%>

<%@page import="java.text.DecimalFormat"%>
<%@page import="model.Transaction"%>
<%@page import="java.util.ArrayList"%>
<%@page import="model.Member"%>
<%@ page contentType="text/html" pageEncoding="UTF-8"%>

<%
    String ctx = request.getContextPath();
    String cusId = (String) request.getAttribute("customerId");
    String startDate = (String) request.getAttribute("startDate");
    String endDate = (String) request.getAttribute("endDate");
    ArrayList<Transaction> transactions = (ArrayList<Transaction>) request.getAttribute("transactions");

    DecimalFormat money = new DecimalFormat("#,###");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Chi tiết Doanh thu Khách hàng</title>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" href="<%=ctx%>/MSView/revdetailview.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>
  <header class="header">
    <div class="container">
        <a class="btn-back" href="<%=ctx%>/CustomerStatServlet?category=customer&type=byRevenue&startDate=<%=startDate%>&endDate=<%=endDate%>">Quay lại</a>
        
        <h1 class="title">Danh sách các Giao dịch</h1>
        
        <div style="width: 80px;"></div> 
    </div>
  </header>

  <main class="wrap">
    <div class="info-bar">
        <div class="info-box">Ngày bắt đầu: <%=startDate%></div>
        <div class="info-box">Ngày kết thúc: <%=endDate%></div>
        <div class="info-box large">Khách hàng: <%=cusId%></div>
    </div>  
    
    <div class="data-frame">
      <div class="table-wrap data-list">
        <table>
          <thead>
            <tr>
              <th class="w80">STT</th>
              <th class="w120">ID Giao dịch</th>
              <th class="w120">Ngày</th>
              <th>Phương thức Thanh Toán</th>
              <th class="w100">ID Nhân viên</th>
              <th class="num w100">Số vé</th>
              <th class="num">Tổng tiền</th>
            </tr>
          </thead>
          <tbody>
            <% 
              double sumTotal = 0.0;
              int sumTickets = 0;
              int stt = 1;

              if (transactions == null || transactions.isEmpty()) { 
            %>
              <tr><td colspan="5" class="empty">Không có giao dịch trong khoảng thời gian này.</td></tr>
            <% } else {
                for (Transaction tx : transactions) {
                  double totalAmount = tx.getTotalAmount();
                  int ticketCount = tx.getTicketCount();
                  sumTotal += totalAmount;
                  sumTickets += ticketCount;
                  
                  String salerId = "-";
                  if(tx.getSaler() != null) {                    
                    salerId = tx.getSaler().getId();
                  }
            %>
              <tr>
                <td><%= stt %></td>
                <td><%=tx.getId()%></td>
                <td><%= (tx.getDate()!=null ? new java.text.SimpleDateFormat("yyyy-MM-dd").format(tx.getDate()) : "") %></td>
                <td><%=tx.getPaymentMethod()%></td>
                <td><%= salerId %></td>
                <td class="num"><%= ticketCount %></td>
                <td class="num"><strong><%= money.format(totalAmount).replace(',', '.') %> VNĐ</strong></td>
              </tr>
            <% 
                stt++;
                    } 
                } 
            %>
          </tbody>
          <% if (transactions != null && !transactions.isEmpty()) { %>
          <tfoot>
            <tr class="total-row">
              <td colspan="5" style="text-align:right"><strong>Tổng cộng</strong></td>
              <td class="num"><strong><%= sumTickets %></strong></td>
              <td class="num"><strong><%= money.format(sumTotal).replace(',', '.') %> VNĐ</strong></td>
            </tr>
          </tfoot>
          <% } %>
        </table>
      </div>
    </div>
  </main>
</body>
</html>
