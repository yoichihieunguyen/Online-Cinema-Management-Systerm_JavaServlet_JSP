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
import java.util.List;

public class Theater implements Serializable {
    private int id;
    private String name;
    private int capacity;
    private ArrayList<Seat> seat;  
    private Format format;

    public Theater() {
        super();
        this.seat = new ArrayList<>();
    }

    public Theater(int id, String name, int capacity, String description) {
        super();
        this.id = id;
        this.name = name;
        this.capacity = capacity;
        this.seat = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<Seat> getSeat() {
        return seat;
    }

    public void setSeat(ArrayList<Seat> seat) {
        this.seat = seat;
    }

    public Format getFormat() {
        return format;
    }

    public void setFormat(Format format) {
        this.format = format;
    }
}
