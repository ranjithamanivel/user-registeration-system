package com.example.demo.repository;

import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;

@Repository
public class UserRepository {
    @Autowired
    private DataSource dataSource;

    public String saveUser(User user){
        try {
            Connection conn = dataSource.getConnection();
            String sql = "INSERT INTO users (name, email, password) VALUES (?, ?, ?)";
            PreparedStatement ps=conn.prepareStatement(sql);
            ps.setString(1,user.getName());
            ps.setString(2,user.getEmail());
            ps.setString(3,user.getPassword());
            ps.executeUpdate();
            return "User Registered Successfully";
        }catch(Exception e){
            e.printStackTrace();
            return "Error saving user";
        }
    }

}
