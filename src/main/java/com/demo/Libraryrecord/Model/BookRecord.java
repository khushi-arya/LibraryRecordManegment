package com.demo.Libraryrecord.Model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "bookRecord")
public class BookRecord {
    @Id
    private String bookid;
    private String bookName;
    private String booktitle;



}
