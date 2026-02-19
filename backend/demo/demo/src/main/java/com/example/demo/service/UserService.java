package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
   private UserRepository userRepository;

    public String registerUser(User user) {

        if(user.getEmail()==null || user.getEmail().isEmpty()){
            return "Email is required";
        }

        return userRepository.saveUser(user);
    }


}
