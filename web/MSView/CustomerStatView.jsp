<%-- 
    Document   : CustomerStatView
    Created on : Oct 19, 2025, 11:39:42 PM
    Author     : macbook
--%>

<%@ page contentType="text/html" pageEncoding="UTF-8" 
         import="model.Member, model.CustomerStat, java.util.List, java.text.DecimalFormat, java.text.SimpleDateFormat" %>
<%
    String ctx = request.getContextPath();

    String startDate = (String) request.getAttribute("startDate");
    String endDate = (String) request.getAttribute("endDate");

    List<CustomerStat> stats = (List<CustomerStat>) request.getAttribute("stats");

    DecimalFormat money = new DecimalFormat("#,###");
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
%>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Thống kê Khách hàng theo Doanh thu</title>
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <link rel="stylesheet" href="<%=ctx%>/MSView/cusstatview.css?v=<%= System.currentTimeMillis() %>">
</head>
<body>

  <header class="header">
    <div class="container">
        <a class="btn-back" href="<%=ctx%>/MSView/StatisticMenuView.jsp">Quay lại</a>
        
        <h1 class="title">Thống kê Khách hàng theo Doanh Thu</h1>
        <div style="width: 80px;"></div> 
    </div>
  </header>

  <main class="wrap">
    <form class="filter" method="get" action="<%=ctx%>/CustomerStatServlet">
      <input type="hidden" name="category" value="customer">
      <input type="hidden" name="type" value="byRevenue">
      <div class="row">
        <label for="startDate">Từ ngày:</label>
        <input class="input" type="date" id="startDate" name="startDate" value="<%= startDate!=null?startDate:"" %>">

        <label for="endDate" class="ml24">Đến ngày:</label>
        <input class="input" type="date" id="endDate" name="endDate" value="<%= endDate!=null?endDate:"" %>">

        <button class="btn" type="submit">Xem</button>
      </div>
    </form>
        
    <% if (request.getAttribute("error") != null) { %>
      <div class="error-box"><%= request.getAttribute("error") %></div>
    <% } %>
        
    <% if (stats != null) { %>
      <% if (stats.isEmpty()) { %>
        <div class="empty">Không có khách hàng nào (đã đăng ký) có dữ liệu trong khoảng thời gian đã chọn.</div>
      <% } else { %>
        <div class="data-frame">
          <div class="table-wrap data-list">
            <table>
              <thead>
                <tr>
                  <th class="w80">STT</th>
                  <th class="w80">ID</th>
                  <th>Tên Khách hàng</th>
                  <th class="w120">Ngày ĐK</th>
                  <th class="num w100">Số vé</th>
                  <th class="num w160">Tổng Doanh thu</th>
                </tr>
              </thead>
              <tbody>
                <% 
                    int stt = 1;
                    for (CustomerStat cs : stats) {
                    String regDateStr = "-";
                    if(cs.getRegDate() != null) {
                        regDateStr = dateFormat.format(cs.getRegDate());
                    }
                %>
                  <tr class="clickable" data-customer-id="<%= cs.getId() %>">
                    <td><%= stt %></td>
                    <td><%= cs.getId() %></td>
                    <td><%= cs.getName() %></td>
                    <td><%= regDateStr %></td>
                    <td class="num"><%= cs.getTickets() %></td>
                    <td class="num"><strong><%= money.format(cs.getTotalRevenue()).replace(',', '.') %> VNĐ</strong></td>
                  </tr>
                <% stt++;
                    } %>
              </tbody>
            </table>
          </div>
        </div>
        
        <form id="rowSubmit" action="<%=ctx%>/TransactionServlet" method="get" style="display:none">
          <input type="hidden" name="action" value="cusDetail">
          <input type="hidden" name="customerId" id="hidCustomerId">
          <input type="hidden" name="startDate" value="<%= startDate %>">
          <input type="hidden" name="endDate" value="<%= endDate %>">
        </form>

        <script>
          document.querySelectorAll('tr.clickable').forEach(tr => {
            tr.addEventListener('click', () => {
              document.getElementById('hidCustomerId').value = tr.dataset.customerId;
              document.getElementById('rowSubmit').submit();
            });
          });
        </script>
        
        <% } %>
    <% } %>
  </main>

</body>
</html>
