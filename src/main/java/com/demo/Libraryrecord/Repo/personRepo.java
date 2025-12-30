package com.demo.Libraryrecord.Repo;

import com.demo.Libraryrecord.Model.PersonRecord;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface personRepo extends MongoRepository<PersonRecord,String> {
    PersonRecord findByUsername(String username);
}
//Then Spring Boot automatically creates the code behind this method.
//
//So even though you don’t write the code, Spring writes it for you.
//findByUsername(...)
//Spring writes this internally (example):
//
//java
//Copy code
//db.persons.find({ username : "arya" })
//
//
//You call → repo.findByUsername("arya")
//          ↓
//Spring sees "findByUsername"
//        ↓
//Spring builds MongoDB query
//          ↓
//MongoDB returns the document
//          ↓
//Spring gives you PersonRecord
