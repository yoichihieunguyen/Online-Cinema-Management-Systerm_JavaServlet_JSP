/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import model.Actor;
import model.Genre;
import model.Movie;
import model.Format;


/**
 *
 * @author macbook
 */
public class MovieDAO extends DAO{
    public MovieDAO(){
        super();
    }
    
    public ArrayList<Movie> searchMovies(String key, boolean includeGAF) {
        ArrayList<Movie> list = new ArrayList<>();

        String sql =
            "SELECT id, title, director, duration, releaseDate, ageCensor, language, description " +
            "FROM tblMovie " +
            "WHERE title LIKE ?" +
            "ORDER BY title";

        String like = "%" + (key == null ? "" : key.trim()) + "%";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, like);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Movie m = new Movie();
                    m.setId(rs.getString("id"));
                    m.setTitle(rs.getString("title"));
                    m.setDirector(rs.getString("director"));
                    m.setDuration(rs.getInt("duration"));
                    m.setReleaseDate(rs.getString("releaseDate"));     
                    m.setAgeCensor(rs.getString("ageCensor"));
                    m.setLanguage(rs.getString("language"));
                    m.setDescription(rs.getString("description"));

                    m.setGenres(getGenresByMovieId(m.getId()));
                    
                    if (includeGAF) {
                        m.setActors(getActorsByMovieId(m.getId()));
                        m.setFormats(getFormatsByMovieId(m.getId()));
                    }
                    
                    list.add(m);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void loadDetailsForMovie(Movie m) {
        if (m == null) return;
        if (m.getGenres() == null || m.getGenres().isEmpty()) {
            m.setGenres(getGenresByMovieId(m.getId()));
        }
        if (m.getActors() == null || m.getActors().isEmpty()) {
            m.setActors(getActorsByMovieId(m.getId()));
        }
        if (m.getFormats() == null || m.getFormats().isEmpty()) {
            m.setFormats(getFormatsByMovieId(m.getId()));
        }
    }

    public ArrayList<Genre> getGenresByMovieId(String movieId) {
        ArrayList<Genre> res = new ArrayList<>();
        String sql =
            "SELECT g.id, g.name " +
            "FROM tblGenre g JOIN tblMovieGenre mg ON g.id = mg.tblGenreid " +
            "WHERE mg.tblMovieid = ? ORDER BY g.name";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, movieId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Genre g = new Genre();
                    g.setId(rs.getString("id"));
                    g.setName(rs.getString("name"));

                    res.add(g);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return res;
    }

    public ArrayList<Actor> getActorsByMovieId(String movieId) {
        ArrayList<Actor> res = new ArrayList<>();
        String sql =
            "SELECT a.id, a.name " +
            "FROM tblActor a JOIN tblMovieActor ma ON a.id = ma.tblActorid " +
            "WHERE ma.tblMovieid = ? ORDER BY a.name";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, movieId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Actor a = new Actor();
                    a.setId(rs.getString("id"));
                    a.setName(rs.getString("name"));
                    
                    res.add(a);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return res;
    }

    public ArrayList<Format> getFormatsByMovieId(String movieId) {
        ArrayList<Format> res = new ArrayList<>();
        String sql =
            "SELECT f.id, f.name " +
            "FROM tblFormat f JOIN tblMovieFormat mf ON f.id = mf.tblFormatid " +
            "WHERE mf.tblMovieid = ? ORDER BY f.name";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, movieId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Format f = new Format();
                    f.setId(rs.getInt("id"));
                    f.setName(rs.getString("name"));

                    res.add(f);
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
        return res;
    }
}
