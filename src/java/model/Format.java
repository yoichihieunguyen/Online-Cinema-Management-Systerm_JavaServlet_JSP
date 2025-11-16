/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ADMIN
 */

import java.io.Serializable;

public class Format implements Serializable {
    private int id;
    private String name;
    private String des;

    public Format() {}

    public Format(int id, String name) {
        this.id = id;
        this.name = name;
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
    
    public String getDes() { 
        return des; 
    }
    public void setDes(String des) { 
        this.des = des; 
    }
    
}

