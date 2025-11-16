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
import java.math.BigDecimal;

public class PricePolicy implements Serializable {
    private int id;
    private Format format;   
    private String seatLevel; 
    private String seatType;  
    private BigDecimal price; 

    public PricePolicy() {}

    public PricePolicy(int id, Format format, String seatLevel, String seatType, BigDecimal price) {
        this.id = id;
        this.format = format;
        this.seatLevel = seatLevel;
        this.seatType = seatType;
        this.price = price;
    }

    public int getId() { 
        return id; 
    }
    public void setId(int id) { 
        this.id = id; 
    }

    public Format getFormat() { 
        return format; 
    }
    public void setFormat(Format format) { 
        this.format = format; 
    }

    public String getSeatLevel() { 
        return seatLevel; 
    }
    public void setSeatLevel(String seatLevel) { 
        this.seatLevel = seatLevel; 
    }

    public String getSeatType() { 
        return seatType; 
    }
    public void setSeatType(String seatType) { 
        this.seatType = seatType; 
    }

    public BigDecimal getPrice() { 
        return price; 
    }
    public void setPrice(BigDecimal price) { 
        this.price = price; 
    }
}
