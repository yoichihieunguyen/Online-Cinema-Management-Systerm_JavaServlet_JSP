/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author macbook
 */
import java.io.Serializable;

public class MovieGenre implements Serializable {
    private Genre genre;
    private Movie movie;

    public MovieGenre() {
        super();
    }

    public MovieGenre(Genre genre, Movie movie) {
        super();
        this.genre = genre;
        this.movie = movie;
    }

    public Genre getGenre() {
        return genre;
    }

    public void setGenre(Genre genre) {
        this.genre = genre;
    }
    public Movie getMovie() {
        return movie;
    }
    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}
