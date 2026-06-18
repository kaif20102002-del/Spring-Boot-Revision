package com.kaif.api.repositary;

import com.kaif.api.entity.Entity;
import org.bson.types.ObjectId;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JournalEntryRepositary extends MongoRepository<Entity, ObjectId> {
}
