/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package controller;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import DAO.MemberDAO;
import model.Member;

/**
 *
 * @author macbook
 */
@WebServlet(name ="LoginServlet", urlPatterns={"/LoginServlet"})
public class LoginServlet extends HttpServlet{
    
    private static final long serialVersionUID = 1L;
    private MemberDAO accountDAO;
    
    @Override
    public void init(){
        accountDAO = new MemberDAO();
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        if(password == null || password.trim().isEmpty()){
            request.setAttribute("errorMessage", "Hãy điền mật khẩu");
            request.getRequestDispatcher("Login/login.jsp").forward(request, response);
        }
        
        Member acc = new Member();
        acc.setUsername(username);
        acc.setPassword(password);
        
        try{
            if(accountDAO.checkLogin(acc)){
                HttpSession session = request.getSession();
                session.setAttribute("user", acc);
                if(acc.getRole().equals("cus")){
                    response.sendRedirect(request.getContextPath() + "/MovieServlet");
                }else if(acc.getRole().equals("ms")){
                    response.sendRedirect(request.getContextPath() + "/MSView/ManagementHomeView.jsp");
                }
            
                
            }else{
                request.setAttribute("errorMessage", "Sai tài khoản/ mật khẩu");
                request.getRequestDispatcher("Login/login.jsp").forward(request, response);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException{
        request.getRequestDispatcher("Login/login.jsp").forward(request, response);
    }
                
}
