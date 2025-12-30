package com.demo.Libraryrecord.Controller;

import com.demo.Libraryrecord.Model.PersonRecord;
import com.demo.Libraryrecord.Service.personService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Librarydata")
public class personEntry {

    @Autowired
    private personService personService;

    // Create person
    @PostMapping
    public ResponseEntity<PersonRecord> savePerson(@RequestBody PersonRecord person) {
        PersonRecord saved = personService.sava_data(person);
        return ResponseEntity.ok(saved);
    }

    // Get all persons
    @GetMapping
    public List<PersonRecord> showAllPersons() {
        return personService.get_data();
    }

    // Update person by username
    @PutMapping("/{username}")
    public ResponseEntity<PersonRecord> updatePerson(
            @PathVariable String username,
            @RequestBody PersonRecord person) {
        PersonRecord personInDb = personService.get_data_byusername(username);
        if (personInDb == null) {
            return ResponseEntity.notFound().build();
        }

        personInDb.setUsername(person.getUsername());
        personInDb.setPassword(person.getPassword());

        PersonRecord updated = personService.sava_data(personInDb);
        return ResponseEntity.ok(updated);
    }
}
