package com.kaif.api.Controller;

import com.kaif.api.entity.Entity;
import com.kaif.api.entity.User;
import com.kaif.api.service.JournalEntryService;
import com.kaif.api.service.UserService;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/journal")
public class JournalEntryContyrollerv2 {

@Autowired
   private JournalEntryService journalEntryService;
@Autowired
private UserService userService;

    @GetMapping
    public ResponseEntity<?>getallJournalEntriesOfUser()
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName =authentication.getName();
        User user= userService.findByUserName(userName);
        List<Entity> all=journalEntryService.getall();
        if(all!=null && !all.isEmpty()){
            return  new ResponseEntity<>(all,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    @PostMapping("/pp")
    public ResponseEntity<Entity> createentry(@RequestBody Entity myEntry)
    {
        try {
            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            String userName=authentication.getName();
            myEntry.setDate(LocalDateTime.now());
            journalEntryService.saveEntry(myEntry,userName);
            return new ResponseEntity<>(myEntry,HttpStatus.CREATED);
        } catch (Exception e) {
            e.printStackTrace();
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }
    }
    @GetMapping("id/{myId}")
    public ResponseEntity<Entity> getbyid(@PathVariable ObjectId myId)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName=authentication.getName();
        User user = userService.findByUserName(userName);
      List<Entity> collect=  user.getJournalEntries().stream().filter(x->x.getId().equals(myId)).collect(Collectors.toList());
        if(!collect.isEmpty()){
            Optional<Entity> entity=journalEntryService.findById(myId);
            if(entity.isPresent()){
                return new ResponseEntity<>(entity.get(), HttpStatus.OK);
        }
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    @DeleteMapping("id/{myId}")
    public ResponseEntity<Entity> deleateById(@PathVariable ObjectId myId)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName=authentication.getName();
       boolean removed= journalEntryService.deleteById(myId,userName);
       if(removed){
           return new ResponseEntity<>(HttpStatus.NO_CONTENT);
       }else {
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    }
    @PutMapping("/id/{id}")
    public ResponseEntity<Entity> updatejournalbyid(@PathVariable ObjectId id,@RequestBody Entity newEntry)
    {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userName=authentication.getName();
        User user = userService.findByUserName(userName);
        List<Entity> collect=  user.getJournalEntries().stream().filter(x->x.getId().equals(id)).collect(Collectors.toList());
        if(!collect.isEmpty()){
            Optional<Entity> entity=journalEntryService.findById(id);
            if(entity.isPresent()){
                Entity old = entity.get();
                old.setContent(newEntry.getContent()!=null && !newEntry.equals("") ? newEntry.getContent() : old.getContent());
                old.setTitle(newEntry.getTitle()!=null && !newEntry.getTitle().equals("")? newEntry.getTitle():old.getTitle());
                journalEntryService.saveEntry(old);
                return new ResponseEntity<>(old,HttpStatus.OK);

            }
        }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

}
