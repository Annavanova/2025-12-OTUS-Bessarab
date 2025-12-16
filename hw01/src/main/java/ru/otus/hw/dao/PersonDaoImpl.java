package ru.otus.hw.dao;

import ru.otus.hw.domain.Person;

public class PersonDaoImpl implements PersonDao{
    public Person findByName(String name) {
        return new Person(name, 18);
    }
}
