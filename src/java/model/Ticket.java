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
import java.math.BigDecimal;

public class Ticket implements Serializable {
    private String code;       
    private BigDecimal price; 
    private int status;       
    private Showtime showtime; 
    private Seat seat;        
    private Transaction transaction; 
    
    public Ticket() {
        super();
    }

    public Ticket(String code, BigDecimal price, int status, Showtime showtime, Seat seat, Transaction transaction) {
        super();
        this.code = code;
        this.price = price;
        this.status = status;
        this.showtime = showtime;
        this.seat = seat;
        this.transaction = transaction;
    }

    public String getCode() {
        return code;
    }
    public void setCode(String code) {
        this.code = code;
    }

    public BigDecimal getPrice() {
        return price;
    }
    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public int getStatus() {
        return status;
    }
    public void setStatus(int status) {
        this.status = status;
    }

    public Showtime getShowtime() {
        return showtime;
    }
    public void setShowtime(Showtime showtime) {
        this.showtime = showtime;
    }

    public Seat getSeat() {
        return seat;
    }
    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public Transaction getTransaction() {
        return transaction;
    }
    public void setTransaction(Transaction transaction) {
        this.transaction = transaction;
    }
}