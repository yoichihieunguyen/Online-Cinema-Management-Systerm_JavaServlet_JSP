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
import java.util.ArrayList;

public class Movie implements Serializable {
    private String id;
    private String title;
    private String director;
    private int duration;
    private String releaseDate;
    private String description;
    private String language;
    private String ageCensor;

    private ArrayList<Genre> genres;
    private ArrayList<Actor> actors;
    private ArrayList<Format> formats;

    public Movie() {
        super();
        this.genres = new ArrayList<>();
        this.actors = new ArrayList<>();
        this.formats = new ArrayList<>();
    }

    public Movie(String id, String title, String director, int duration, String releaseDate, String language, String description, String ageCensor) {
        super();
        this.id = id;
        this.title = title;
        this.director = director;
        this.duration = duration;
        this.releaseDate = releaseDate;
        this.language = language;
        this.description = description;
        this.ageCensor = ageCensor;
        this.genres = new ArrayList<>();
        this.actors = new ArrayList<>();
        this.formats = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }
    
    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getAgeCensor() {
        return ageCensor;
    }

    public void setAgeCensor(String ageCensor) {
        this.ageCensor = ageCensor;
    }

    public ArrayList<Genre> getGenres() {
        return genres;
    }

    public void setGenres(ArrayList<Genre> genres) {
        this.genres = genres;
    }

    public ArrayList<Actor> getActors() {
        return actors;
    }

    public void setActors(ArrayList<Actor> actors) {
        this.actors = actors;
    }

    public ArrayList<Format> getFormats() {
        return formats;
    }

    public void setFormats(ArrayList<Format> formats) {
        this.formats = formats;
    }
}
