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

public class Customer extends Member implements Serializable {
    private Date regDate;         
    private int membershipPoint; 
    private String level;         
    private String status;     

    public Customer() { 
        super(); 
    }

    public Customer(String id, String username, String password, String role, String name, String dob, String address, String email, String phone,
                    Date regDate, int membershipPoint, String level, String status) {
        super(id, username, password, role, name, dob, address, email, phone);
        this.regDate = regDate;
        this.membershipPoint = membershipPoint;
        this.level = level;
        this.status = status;
    }

    public Date getRegDate() { 
        return regDate; 
    }
    public void setRegDate(Date regDate) { 
        this.regDate = regDate; 
    }

    public int getMembershipPoint() {
        return membershipPoint;
    }
    public void setMembershipPoint(int membershipPoint) {
        this.membershipPoint = membershipPoint;
    }

    public String getLevel() {
        return level;
    }
    public void setLevel(String level) {
        this.level = level;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
