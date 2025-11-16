/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author macbook
 */
import model.CustomerStat;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.*;

public class CustomerStatDAO extends DAO {

    public CustomerStatDAO() {
        super();
    }

    public ArrayList<CustomerStat> getCustomerStat(String startDate, String endDate) {
        ArrayList<CustomerStat> list = new ArrayList<>();
        String sql =
            "SELECT " +
            "    c.tblMemberid AS customerId, " +
            "    m.name AS customerName, " +
            "    c.regDate AS regDate, " +
            "    COUNT(tk.code) AS tickets, " +
            "    COALESCE(SUM(tk.price), 0) AS totalRevenue " +
            "FROM " +
            "    tblCustomer c " +
            "JOIN " +
            "    tblMember m ON c.tblMemberid = m.id " +
            "LEFT JOIN " +
            "    tblTransaction t ON c.tblMemberid = t.tblCustomerid " +
            "    AND t.date >= ? AND t.date < DATE_ADD(?, INTERVAL 1 DAY) " +
            "LEFT JOIN " +
            "    tblTicket tk ON t.id = tk.tblTransactionid " +
            "WHERE " +
            "    c.regDate <= ? " +
            "GROUP BY " +
            "    c.tblMemberid, m.name, c.regDate";

        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, startDate); 
            ps.setString(2, endDate);   
            ps.setString(3, endDate);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CustomerStat cs = new CustomerStat();
                    cs.setId(rs.getString("customerId")); 
                    cs.setName(rs.getString("customerName")); 
                    cs.setRegDate(rs.getDate("regDate"));
                    cs.setTickets(rs.getInt("tickets"));
                    cs.setTotalRevenue(rs.getDouble("totalRevenue"));

                    list.add(cs);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        list.sort((a, b) -> {
            int c = Double.compare(b.getTotalRevenue(), a.getTotalRevenue());
            if (c != 0) return c;
            return a.getName().compareToIgnoreCase(b.getName());
        });

        return list;
    }
}