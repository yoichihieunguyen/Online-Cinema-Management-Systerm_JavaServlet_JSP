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

public class Saler extends Staff implements Serializable {

    public Saler() {
        super();
    }

    public Saler(String id, String username, String password, String name, String dob, String address, String email, String phone, String position) {
        super(id, username, password, name, dob, address, email, phone, "saler", position);
    }
}
