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
import java.sql.Date;
import java.sql.Time;

public class Showtime implements Serializable {
    private String id;    
    private Date date;     
    private Time time;     
    private Theater theater;
    private Movie movie;

    public Showtime() {
        super();
    }

    public Showtime(String id, Date date, Time time, Theater theater, Movie movie) {
        super();
        this.id = id;
        this.date = date;
        this.time = time;
        this.theater = theater;
        this.movie = movie;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    public Theater getTheater() {
        return theater;
    }

    public void setTheater(Theater theater) {
        this.theater = theater;
    }

    public Movie getMovie() {
        return movie;
    }

    public void setMovie(Movie movie) {
        this.movie = movie;
    }
}
