package org.example;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class PersonService {
    private List<Person> people;

    @PostConstruct
    public void init() {
        people = new ArrayList<>();
        people.add(new Person("Janek", "Zieliński"));
        people.add(new Person("Apolonia", "Dyksa"));
    }

    public List<Person> getPeople() {
        return new ArrayList<>(people);
    }

    public Optional<Person> getPerson(int index) {
        if (index >= 0 && index < people.size()) {
            return Optional.of(people.get(index));
        }
        return Optional.empty();
    }

    public void addPerson(Person person) {
        people.add(person);
    }

    public boolean setPerson(int index, Person person) {
        if (index >= 0 && index < people.size()) {
            people.set(index, person);
            return true;
        }
        return false;
    }

    public boolean removePerson(int index) {
        if (index >= 0 && index < people.size()) {
            people.remove(index);
            return true;
        }
        return false;
    }

    public int size() {
        return people.size();
    }
}

