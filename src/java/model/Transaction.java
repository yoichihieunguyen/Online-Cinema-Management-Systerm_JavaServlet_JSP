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
import java.sql.Date;

public class Transaction implements Serializable {
    private String id;             
    private Date date;              
    private String paymentMethod;  
    private ArrayList<Ticket> tickets;   
    private Customer customer;    
    private Saler saler;
    
    private double totalAmount;
    private int ticketCount;

    public Transaction() {
        super();
    }

    public Transaction(String id, Date date, String paymentMethod, ArrayList<Ticket> tickets, Customer customer, Saler saler) {
        super();
        this.id = id;
        this.date = date;
        this.paymentMethod = paymentMethod;
        this.tickets = tickets;
        this.customer = customer;
        this.saler = saler;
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

    public String getPaymentMethod() {
        return paymentMethod;
    }
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public ArrayList<Ticket> getTickets() {
        return tickets;
    }
    public void setTickets(ArrayList<Ticket> tickets) {
        this.tickets = tickets;
    }

    public Customer getCustomer() {
        return customer;
    }
    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Saler getSaler() {
        return saler;
    }
    public void setSaler(Saler saler) {
        this.saler = saler;
    }   
    public double getTotalAmount() {
        return totalAmount;
    }
    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }
    
    public int getTicketCount() {
        return ticketCount;
    }    

    public void setTicketCount(int ticketCount) {
        this.ticketCount = ticketCount;
    }
}