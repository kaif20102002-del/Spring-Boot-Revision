package com.kaif.api.service;

import com.kaif.api.entity.User;
import com.kaif.api.repositary.UserRepositary;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.List;

import static org.mockito.Mockito.*;

public class UserDetailsServiceImplTest {
    @InjectMocks
    private UserDetailService userDetailService;

    @Mock
    private UserRepositary userRepositary;

    @BeforeEach
    void setup() {
        MockitoAnnotations.initMocks(this);
    }
@Disabled
    @Test
    void loadUserByUserNameTest() {
        User user = new User();
        user.setUserName("Ram");
        user.setPassword("dggyhj");
        user.setRoles(List.of("USER"));
        when(userRepositary.findByUserName(ArgumentMatchers.anyString())).thenReturn(user);
        UserDetails userDetails = userDetailService.loadUserByUsername("Ram");
        Assertions.assertNotNull(userDetails);
    }
}
