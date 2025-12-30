package com.demo.Libraryrecord.Repo;

import com.demo.Libraryrecord.Model.BookRecord;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface BookRepo extends MongoRepository<BookRecord,String> {
}
