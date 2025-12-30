package com.demo.Libraryrecord.Service;


import com.demo.Libraryrecord.Model.BookRecord;
import com.demo.Libraryrecord.Repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepo bookrepo;

    public BookRecord save_records(BookRecord bookrecord){
        return bookrepo.save(bookrecord);
    }

    public List<BookRecord> get_records(){
        return bookrepo.findAll();
    }








}
