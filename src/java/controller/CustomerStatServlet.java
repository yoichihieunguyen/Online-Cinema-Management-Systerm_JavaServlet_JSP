/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import jakarta.servlet.RequestDispatcher;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.List;
import DAO.CustomerStatDAO;
import model.CustomerStat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 *
 * @author macbook
 */
@WebServlet(name = "CustomerStatServlet", urlPatterns = {"/CustomerStatServlet"})
public class CustomerStatServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

      String category = req.getParameter("category");
      String type = req.getParameter("type");

      if ("customer".equalsIgnoreCase(category) && "byRevenue".equalsIgnoreCase(type)) {
          
          String startDateStr = req.getParameter("startDate");
          String endDateStr = req.getParameter("endDate");
          LocalDate today = LocalDate.now();
          String err = null;

          if(startDateStr == null || startDateStr.isEmpty()){
              startDateStr = today.toString();
          }
          if (endDateStr == null || endDateStr.isEmpty()) {
                endDateStr = today.toString();
          }
          
          LocalDate startDate = null;
          LocalDate endDate = null;
          
          try{
              startDate = LocalDate.parse(startDateStr);
              endDate = LocalDate.parse(endDateStr);
              if (endDate.isBefore(startDate)) {
                    err = "Khoảng thời gian không hợp lệ";
                }
          }catch(DateTimeParseException e){
              e.printStackTrace();
          }
          
          if(err == null){
              CustomerStatDAO dao = new CustomerStatDAO();
              List<CustomerStat> stats = dao.getCustomerStat(startDate.toString(), endDate.toString());
              req.setAttribute("stats", stats);         
          }else{
              req.setAttribute("error", err);
          }
          
          req.setAttribute("startDate", startDateStr);
          req.setAttribute("endDate", endDateStr);

          Object ms = req.getSession().getAttribute("user");
          if (ms != null) req.setAttribute("ms", ms);

          req.getRequestDispatcher("/MSView/CustomerStatView.jsp").forward(req, resp);
          return;
      }

      req.setAttribute("msg", "Hãy chọn đúng loại/kểu thống kê.");
      req.getRequestDispatcher("/MSView/StatisticMenuView.jsp").forward(req, resp);
    }

}
