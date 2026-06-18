package com.kaif.api.service;

import com.kaif.api.entity.Entity;
import com.kaif.api.entity.User;
import com.kaif.api.repositary.JournalEntryRepositary;
import org.bson.types.ObjectId;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Component
public class JournalEntryService {
    @Autowired
    JournalEntryRepositary journalEntryRepositary;
    @Autowired
    private UserService userService;
   // @Transactional
    public void saveEntry(Entity entity, String userName){
        try { User users=userService.findByUserName(userName);
            entity.setDate(LocalDateTime.now());
            Entity saved= journalEntryRepositary.save(entity);
            users.getJournalEntries().add(saved);
            //user.setUserName(null) use for tractional annotation for rooling back with error
            userService.saveUser(users);

        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("error ocuured during saving a entry",e);
        }

    }
    public void saveEntry(Entity entity){
        journalEntryRepositary.save(entity);
    }
    public List<Entity>getall(){
        return journalEntryRepositary.findAll();
    }
    public Optional<Entity>findById(ObjectId id){
        return journalEntryRepositary.findById(id);

    }
    public boolean deleteById(ObjectId id, String userName){
        boolean removed=false;
        try {
        User users=userService.findByUserName(userName);
         removed = users.getJournalEntries().removeIf(x -> x.getId().equals(id));
        if(removed) {
            userService.saveUser(users);
            journalEntryRepositary.deleteById(id);
        }
        } catch (Exception e) {
            System.out.println(e);
            throw new RuntimeException("an error occured during deleting the entry",e);

        }
        return removed;
    }
}
