package com.pluralsight.persondemo;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class PersonController {

    PersonRepository repository;
    PersonService service;

    @Autowired
    public PersonController(PersonRepository repository, PersonService service) {
        this.repository = repository;
        this.service = service;
    }


    @GetMapping("/api/persons")
    public ResponseEntity<List<Person>> getAllPeople() {
        List<Person> people = this.service.getAllPeople();

        return ResponseEntity.status(HttpStatus.I_AM_A_TEAPOT).body(people);
    }

    @GetMapping("/api/persons/{id}")
    public Person getPersonById(@PathVariable Long id) {
        Optional<Person> optionalPerson = this.repository.findById(id);

        if (optionalPerson.isPresent()) {
            return optionalPerson.get();
        } else {
            return null;
        }

    }

    @PostMapping("/api/persons")
    public Person createPerson(@RequestBody Person person) {
        return this.repository.save(person);
    }

    @DeleteMapping("/api/persons/{id}")
    public ResponseEntity<Void> deletePersonBYId(@PathVariable Long id) {
        this.repository.deleteById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/api/persons/{id}")
    public ResponseEntity<Person> updatePersonById(@RequestBody Person updatedPerson,
                                                   @PathVariable Long id) {

        // doesn't match the ID on the path variable... EXPLODE!!!!
        if (updatedPerson.getId() != null && !updatedPerson.getId().equals(id)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        // if updated person object from body is not complete,
        // also bail, returning BAD_REQUEST (400)
        if (updatedPerson.getName() == null || updatedPerson.getAge() == 0) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }

        Person savedPerson = null;
        try {
            savedPerson = this.service.updatePerson(updatedPerson, id);
        } catch (EntityNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        return ResponseEntity.status(HttpStatus.OK).body(savedPerson);


    }

}
