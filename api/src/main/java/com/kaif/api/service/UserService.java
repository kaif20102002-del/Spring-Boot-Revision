package com.kaif.api.service;

import com.kaif.api.entity.User;
import com.kaif.api.repositary.UserRepositary;
import lombok.extern.slf4j.Slf4j;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
@Slf4j
public class UserService {
    @Autowired
     private UserRepositary userRepositary;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public void saveUser(User users){
       userRepositary.save(users);
    }

    public void saveNewUser(User users){
        try{ users.setPassword(passwordEncoder.encode(users.getPassword()));
            users.setRoles(Arrays.asList("USER"));
            userRepositary.save(users);
        } catch (Exception e) {
            log.error("hhhhhhhhhhhhh");
            log.warn("hhhhhhhhhhh");
            log.info("hhhhhhhhhhh");
            throw new RuntimeException(e);
        }
    }

    public List<User>getall(){
        return userRepositary.findAll();

    }
    public Optional<User>findById(ObjectId id){
        return userRepositary.findById(id);

    }
    public void deleteById(ObjectId id){
        userRepositary.deleteById(id);
    }
    public User findByUserName(String userName){
        return  userRepositary.findByUserName(userName);
    }
}
