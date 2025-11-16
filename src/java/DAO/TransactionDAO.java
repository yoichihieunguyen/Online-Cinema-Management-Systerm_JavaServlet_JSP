/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author macbook
 */
import model.Transaction;
import model.Customer;
import model.Saler;

import java.sql.*;
import java.util.ArrayList;

public class TransactionDAO extends DAO {

    public TransactionDAO() { 
        super(); 
    }

    public ArrayList<Transaction> getTransactionsByCustomer( String customerId, String startDate, String endDate) {

        ArrayList<Transaction> list = new ArrayList<>();

        String sql =
            "SELECT t.id, t.date, t.paymentMethod, t.tblSalerid, " +
            "    COUNT(tk.code) AS ticketCount," +
            "    COALESCE(SUM(tk.price), 0) AS totalRevenue " + 
            "FROM tblTransaction t " +
            "LEFT JOIN tblTicket tk ON tk.tblTransactionid = t.id " +
            "WHERE " +
            "    t.tblCustomerid = ? " + 
            "    AND t.date >= ? AND t.date < DATE_ADD(?, INTERVAL 1 DAY) " +
            "GROUP BY t.id, t.date, t.paymentMethod, t.tblSalerid " +
            "ORDER BY t.date ASC, t.id ASC";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, customerId);
            ps.setString(2, startDate);
            ps.setString(3, endDate);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Transaction tx = new Transaction();
                    tx.setId(rs.getString("id"));
                    tx.setDate(rs.getDate("date"));
                    tx.setPaymentMethod(rs.getString("paymentMethod"));
                    
                    Customer c = new Customer();
                    c.setId(customerId);
                    tx.setCustomer(c);

                    String salerId = rs.getString("tblSalerid");
                    if (salerId != null) {
                        Saler s = new Saler();
                        s.setId(salerId);
                        tx.setSaler(s);
                    }                 
                    
                    tx.setTotalAmount(rs.getDouble("totalRevenue"));
                    tx.setTicketCount(rs.getInt("ticketCount"));

                    list.add(tx);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
