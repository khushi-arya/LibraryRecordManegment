package com.demo.Libraryrecord.Controller;

import com.demo.Libraryrecord.Model.BookRecord;
import com.demo.Libraryrecord.Model.PersonRecord;
import com.demo.Libraryrecord.Service.BookService;
import com.demo.Libraryrecord.Service.personService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/book")
public class bookEntry {
    @Autowired
    BookService bookService;
    @Autowired
    personService personService;

    @PostMapping
    public BookRecord sava_record(@RequestBody BookRecord  bookRecord){
        return bookService.save_records(bookRecord);
    }

    @GetMapping("/{username}")
    public List<BookRecord> get_records_for_username(@PathVariable String username){
        PersonRecord person = personService.get_data_byusername(username);
        if (person == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }
        // Always return non-null list
        return person.getBooklist();
    }



}
