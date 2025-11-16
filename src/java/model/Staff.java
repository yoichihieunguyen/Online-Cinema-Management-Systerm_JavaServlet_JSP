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

public class Staff extends Member implements Serializable {
    private String position;

    public Staff() {
        super();
    }

    public Staff(String id, String username, String password, String name, String dob, String address, String email, String phone, String role, String position) {
        super(id, username, password, role, name, dob, address, email, phone);
        this.position = position;
    }

    public String getPosition() {
        return position;
    }
    public void setPosition(String position) {
        this.position = position;
    }
}
