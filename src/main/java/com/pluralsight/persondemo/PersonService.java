package com.pluralsight.persondemo;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    PersonRepository repository;

    @Autowired
    public PersonService(PersonRepository personRepository) {
        this.repository = personRepository;
    }

    public Person updatePerson(Person updatedPerson, Long id) {

        Person originalPerson = this.repository.findById(id).orElse(null);
        if (originalPerson == null) {
            System.out.println("throwing that exception");
            throw new EntityNotFoundException("This Id is not found!");
        }


        originalPerson.setAge(updatedPerson.getAge());
        originalPerson.setName(updatedPerson.getName());
        Person savedPerson = this.repository.save(originalPerson);

        return savedPerson;
    }

    public List<Person> getAllPeople() {
        return this.repository.findAll();
    }
    public Person getPersonById(Long id) {
        Person person = this.repository.findById(id).orElse(null);

        if (person == null) {
            throw new EntityNotFoundException();
        }
        return person;
    }




    public Person createPerson(Person person) {
        return this.repository.save(person);
    }

    @Transactional
    public void deletePersonBYId(Long id){
        Person person = this.repository.findById(id).orElse(null);

        if (person == null) {
            throw new EntityNotFoundException();
        }
        this.repository.deleteById(id);
    }
}
