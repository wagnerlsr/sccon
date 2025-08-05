package br.com.sccon.geospatial.repository;

import br.com.sccon.geospatial.model.Person;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Repository
public class PersonRepository {

    private final Map<Long, Person> people = new ConcurrentHashMap<>();

    public PersonRepository() {
        initializeData();
    }

    private void initializeData() {
        people.put(1L, new Person(1L, "José da Silva", LocalDate.of(2000, 4, 6), LocalDate.of(2020, 5, 10)));
        people.put(2L, new Person(2L, "Ana Souza", LocalDate.of(1995, 8, 15), LocalDate.of(2018, 1, 20)));
        people.put(3L, new Person(3L, "Carlos Oliveira", LocalDate.of(1988, 12, 1), LocalDate.of(2015, 7, 5)));
    }

    public List<Person> findAllOrderedByName() {
        return people.values().stream()
                .sorted(Comparator.comparing(Person::getName))
                .collect(Collectors.toList());
    }

    public Optional<Person> findById(Long id) {
        return Optional.ofNullable(people.get(id));
    }

    public boolean existsById(Long id) {
        return people.containsKey(id);
    }

    public Person save(Person person) {
        if (person.getId() == null) {
            long newId = people.keySet().stream().max(Long::compareTo).orElse(0L) + 1;
            person.setId(newId);
        }
        people.put(person.getId(), person);
        return person;
    }

    public void deleteById(Long id) {
        people.remove(id);
    }

    public Person update(Long id, Person updatedPerson) {
        if (people.containsKey(id)) {
            updatedPerson.setId(id);
            people.put(id, updatedPerson);
            return updatedPerson;
        }
        return null;
    }

    public Person partialUpdate(Long id, Person partialPerson) {
        Person existingPerson = people.get(id);
        if (existingPerson != null) {
            if (partialPerson.getName() != null) {
                existingPerson.setName(partialPerson.getName());
            }
            if (partialPerson.getDateOfBirth() != null) {
                existingPerson.setDateOfBirth(partialPerson.getDateOfBirth());
            }
            if (partialPerson.getAdmissionDate() != null) {
                existingPerson.setAdmissionDate(partialPerson.getAdmissionDate());
            }
            return existingPerson;
        }
        return null;
    }
}
