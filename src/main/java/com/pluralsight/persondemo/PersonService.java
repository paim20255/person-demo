package com.pluralsight.persondemo;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
