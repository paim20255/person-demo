package com.pluralsight.persondemo;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Long> {

    List<Person> id(Long id);

    void getPersonById(Long id);
}
