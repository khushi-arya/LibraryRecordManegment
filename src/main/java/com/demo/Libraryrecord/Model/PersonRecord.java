package com.demo.Libraryrecord.Model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "person")
public class PersonRecord {

    @Id
    private String id;
    @Indexed(unique = true)
    private String username;
    private String password;

    /// DBRef:-  as a small object containing the
        /// referenced collection name and the referenced document id.

    @DBRef
    private List<BookRecord> booklist;

}
