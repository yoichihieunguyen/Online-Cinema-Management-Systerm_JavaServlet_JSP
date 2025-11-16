/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.ArrayList;


import DAO.TransactionDAO;
import model.Transaction;
import model.Member;

/**
 *
 * @author macbook
 */
@WebServlet(name = "TransactionServlet", urlPatterns = {"/TransactionServlet"})
public class TransactionServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

    String customerId = req.getParameter("customerId");
    String startDate = req.getParameter("startDate");
    String endDate = req.getParameter("endDate");

    if (customerId == null || startDate == null || endDate == null || customerId.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
      resp.sendRedirect(req.getContextPath() + "/MSView/CustomerStatView.jsp");
      return;
    }
    
    Member ms = (Member) req.getSession().getAttribute("user");
    if (ms != null) req.setAttribute("ms", ms);

    TransactionDAO dao = new TransactionDAO();
    ArrayList<Transaction> transactions = dao.getTransactionsByCustomer(customerId, startDate, endDate);

    req.setAttribute("customerId", customerId);
    req.setAttribute("startDate", startDate);
    req.setAttribute("endDate", endDate);
    req.setAttribute("transactions", transactions);

    req.getRequestDispatcher("/MSView/CusRevDetailView.jsp").forward(req, resp);
  }
}
