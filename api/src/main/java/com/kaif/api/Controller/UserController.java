package com.kaif.api.Controller;

import com.kaif.api.API.response.WeatherResponse;
import com.kaif.api.entity.User;
import com.kaif.api.repositary.UserRepositary;
import com.kaif.api.service.UserService;
import com.kaif.api.service.WeatherServicejava;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/user")
public class UserController {
@Autowired
    private UserService userService;
@Autowired
private UserRepositary userRepositary;
@Autowired
private WeatherServicejava weatherServicejava;

@PutMapping("/kk")
    public ResponseEntity<?>updateUser(@RequestBody User users){
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    String userName = authentication.getName();
    User userInDb= userService.findByUserName(userName);
        userInDb.setUserName(users.getUserName());
        userInDb.setPassword(users.getPassword());
        userService.saveNewUser(userInDb);
    return new ResponseEntity<>(HttpStatus.NO_CONTENT);
}
@DeleteMapping
public ResponseEntity<?>updateUser(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
       userRepositary.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping
    public ResponseEntity<?> greeting(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        WeatherResponse weatherResponse = weatherServicejava.getWeather("Mumbai");
        String greeting="";
        if(weatherResponse!=null){
            greeting=", Weather feels like"+ weatherResponse.getCurrent().getFeelslike();
        }
        return new ResponseEntity<>("hi"+authentication.getName()+greeting,HttpStatus.OK);

    }
}
