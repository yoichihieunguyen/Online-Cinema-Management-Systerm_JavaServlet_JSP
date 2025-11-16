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
import DAO.MovieDAO;
import model.Movie;

import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author macbook
 */
@WebServlet(name = "MovieServlet", urlPatterns = {"/MovieServlet"})
public class MovieServlet extends HttpServlet {
    private MovieDAO movieDAO;

    @Override
    public void init() throws ServletException {
        super.init();
        movieDAO = new MovieDAO();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");       
        String action = req.getParameter("action");
        
        if ("detail".equalsIgnoreCase(action)) {
            String idParam = req.getParameter("id");
            Movie selected = null;

            if (idParam != null && !idParam.isEmpty()) {
                ArrayList<Movie> movies = (ArrayList<Movie>) req.getSession().getAttribute("movieList");
                if (movies != null) {
                    for (Movie m : movies) {
                        if (String.valueOf(m.getId()).equals(idParam)) {
                            selected = m;
                            break;
                        }
                    }
                }
            }

            if (selected != null) {
                movieDAO.loadDetailsForMovie(selected);

                req.setAttribute("movie", selected);
                req.getRequestDispatcher("/CustomerView/DetailMovieView.jsp").forward(req, resp);
            } else {
                resp.sendRedirect(req.getContextPath() + "/MovieServlet");
            }
            return; 
        }

        String key = req.getParameter("key");
        if (key == null) key = "";

        ArrayList<Movie> movies = movieDAO.searchMovies(key, false);

        req.setAttribute("key", key == null ? "" : key);
        req.setAttribute("movies", movies);
        
        req.getSession().setAttribute("movieList", movies);

        req.getRequestDispatcher("/CustomerView/CusHomeView.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }

}
