/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Member;

/**
 *
 * @author macbook
 */
public class MemberDAO extends DAO{
    public MemberDAO(){
        super();
    }
    
    public boolean checkLogin(Member user){
        boolean result = false;
        String sql = "SELECT name, role, id FROM tblMember WHERE username = ? AND pass = ?";
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                user.setName(rs.getString("name"));
                user.setRole(rs.getString("role"));
                user.setId(rs.getString("id"));
                result = true;
            }
        }catch(Exception e){
            e.printStackTrace();
        }
        return result;
    }
    
}
