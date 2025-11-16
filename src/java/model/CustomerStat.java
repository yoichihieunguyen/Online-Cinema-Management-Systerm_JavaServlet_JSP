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

public class CustomerStat extends Customer implements Serializable {
    private int tickets;
    private double totalRevenue;  

    public CustomerStat() {
        super();
    }

    public CustomerStat(String customerId, String customerName, Date regDate, int tickets, double totalRevenue) {
        this.tickets = tickets;
        this.totalRevenue = totalRevenue;
    }

    public int getTickets() { 
        return tickets; 
    }
    public void setTickets(int tickets) { 
        this.tickets = tickets; 
    }

    public double getTotalRevenue() { 
        return totalRevenue; 
    }
    public void setTotalRevenue(double totalRevenue) { 
        this.totalRevenue = totalRevenue; 
    }
}
