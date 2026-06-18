package com.kaif.api.service;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class EmailServiceTest {
    @Autowired
    EmailService emailService;
@Disabled
    @Test
     void testSendMail(){
        emailService.sendEmail("kaif20102002@gmail.com","Testig java mail sender","hi ,aap kaise he");
    }
}
