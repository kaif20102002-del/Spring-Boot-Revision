package com.kaif.api.Controller;

import com.kaif.api.entity.User;
import com.kaif.api.service.UserDetailService;
import com.kaif.api.service.UserService;
import com.kaif.api.uttils.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
@Slf4j
public class PublicController {
    @Autowired
    private UserService userService;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private UserDetailService userDetailService;
    @Autowired
    private JwtUtil jwtUtil;

        @GetMapping("/healthcheck")
    public String Healthcheck(){
        return "ok";

    }
    @PostMapping("/signup")
    public void signup(@RequestBody User users){
        userService.saveNewUser(users);
    }
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user){
            try {
                authenticationManager.authenticate
                        (new UsernamePasswordAuthenticationToken(user.getUserName(),user.getPassword()));
                UserDetails userDetails = userDetailService.loadUserByUsername(user.getUserName());
                String jwt = jwtUtil.generateToken(userDetails.getUsername());
                return new ResponseEntity<>(jwt, HttpStatus.OK) ;

            } catch (Exception e) {
                log.error("Exception oocurs while creating a token",e);
                return  new ResponseEntity<>("Token generation is failed",HttpStatus.BAD_REQUEST);
            }

    }
}
