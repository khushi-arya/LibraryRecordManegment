package com.demo.Libraryrecord.Service;

import com.demo.Libraryrecord.Model.BookRecord;
import com.demo.Libraryrecord.Model.PersonRecord;
import com.demo.Libraryrecord.Repo.personRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class personService {
    @Autowired
    private personRepo repo;

    @Autowired
    private BookService bookService;


    @Transactional
    public PersonRecord sava_data(PersonRecord person) {
        List<BookRecord> savedBooks = new ArrayList<>();
        // Save each book first
        for (BookRecord book : person.getBooklist()) {
            savedBooks.add(bookService.save_records(book));
        }
        // Set the saved books as DBRefs
        person.setBooklist(savedBooks);
        // Now save the Person
        return repo.save(person);
    }


    public List<PersonRecord> get_data(){return  repo.findAll();}

    public Optional<PersonRecord> deleteData(String id) {
        Optional<PersonRecord> person = repo.findById(id);
        person.ifPresent(p -> repo.deleteById(id));
        return person;
    }

    public PersonRecord get_data_byusername(String username){
        return repo.findByUsername(username);
    };
}
