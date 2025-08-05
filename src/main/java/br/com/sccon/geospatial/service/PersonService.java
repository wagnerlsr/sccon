
package br.com.sccon.geospatial.service;

import br.com.sccon.geospatial.model.Person;
import br.com.sccon.geospatial.repository.PersonRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class PersonService {

    private final PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public List<Person> findAllPeople() {
        return personRepository.findAllOrderedByName();
    }

    public Person findPersonById(Long id) {
        return personRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Pessoa com id " + id + " não encontrada."));
    }

    public Person createPerson(Person newPerson) {
        if (newPerson.getId() != null && personRepository.existsById(newPerson.getId())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Já existe uma pessoa com o ID " + newPerson.getId());
        }
        return personRepository.save(newPerson);
    }

    public Person updatePerson(Long id, Person updatedPerson) {
        if (!personRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Pessoa com id " + id + " não encontrada.");
        }
        return personRepository.update(id, updatedPerson);
    }

    public Person partialUpdatePerson(Long id, Person partialPerson) {
        if (!personRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Pessoa com id " + id + " não encontrada.");
        }
        return personRepository.partialUpdate(id, partialPerson);
    }

    public void deletePerson(Long id) {
        if (!personRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Pessoa com id " + id + " não encontrada.");
        }
        personRepository.deleteById(id);
    }

    public long calculateAge(Long id, String output) {
        Person person = findPersonById(id);
        LocalDate now = LocalDate.now();

        switch (output.toLowerCase()) {
            case "days":
                return ChronoUnit.DAYS.between(person.getDateOfBirth(), now);
            case "months":
                return ChronoUnit.MONTHS.between(person.getDateOfBirth(), now);
            case "years":
                return ChronoUnit.YEARS.between(person.getDateOfBirth(), now);
            default:
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Formato de saída inválido. Use 'days', 'months' ou 'years'.");
        }
    }

    public BigDecimal calculateSalary(Long id, String output) {
        Person person = findPersonById(id);
        LocalDate now = LocalDate.now();
        long yearsInCompany = ChronoUnit.YEARS.between(person.getAdmissionDate(), now);

        BigDecimal initialSalary = new BigDecimal("1558.00");
        BigDecimal salary = initialSalary;
        BigDecimal bonusPercentage = new BigDecimal("0.18");
        BigDecimal fixedBonus = new BigDecimal("500.00");

        for (int i = 0; i < yearsInCompany; i++) {
            BigDecimal bonus = salary.multiply(bonusPercentage).add(fixedBonus);
            salary = salary.add(bonus);
        }

        switch (output.toLowerCase()) {
            case "full":
                return salary.setScale(2, RoundingMode.HALF_UP);
            case "min":
                BigDecimal minimumWage = new BigDecimal("1302.00");
                return salary.divide(minimumWage, 2, RoundingMode.HALF_UP);
            default:
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Formato de saída inválido. Use 'full' ou 'min'.");
        }
    }
}