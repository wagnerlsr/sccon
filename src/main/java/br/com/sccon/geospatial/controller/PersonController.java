
package br.com.sccon.geospatial.controller;

import br.com.sccon.geospatial.model.Person;
import br.com.sccon.geospatial.service.PersonService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/person")
@Tag(name = "Person", description = "Endpoints para gerenciamento de pessoas")
public class PersonController {

    private final PersonService personService;

    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping
    @Operation(summary = "Lista todas as pessoas",
            description = "Retorna uma lista de pessoas, ordenada em ordem alfabética por nome.")
    @ApiResponse(responseCode = "200", description = "Lista de pessoas retornada com sucesso")
    public ResponseEntity<List<Person>> getAllPeople() {
        return ResponseEntity.ok(personService.findAllPeople());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma pessoa pelo ID",
            description = "Retorna uma pessoa específica com base no ID fornecido.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pessoa encontrada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
    })
    public ResponseEntity<Person> getPersonById(
            @Parameter(description = "ID da pessoa") @PathVariable Long id) {
        return ResponseEntity.ok(personService.findPersonById(id));
    }

    @PostMapping
    @Operation(summary = "Cria uma nova pessoa",
            description = "Cria uma nova pessoa. Um ID será atribuído automaticamente caso não seja fornecido.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Pessoa criada com sucesso",
                    content = @Content(schema = @Schema(implementation = Person.class))),
            @ApiResponse(responseCode = "409", description = "Já existe uma pessoa com o ID fornecido")
    })
    public ResponseEntity<Person> createPerson(@RequestBody Person person) {
        Person newPerson = personService.createPerson(person);
        return new ResponseEntity<>(newPerson, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma pessoa",
            description = "Atualiza todos os dados de uma pessoa existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pessoa atualizada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
    })
    public ResponseEntity<Person> updatePerson(
            @Parameter(description = "ID da pessoa") @PathVariable Long id,
            @RequestBody Person person) {
        return ResponseEntity.ok(personService.updatePerson(id, person));
    }

    @PatchMapping("/{id}")
    @Operation(summary = "Atualiza parcialmente uma pessoa",
            description = "Atualiza apenas os campos fornecidos de uma pessoa existente.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Pessoa atualizada com sucesso"),
            @ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
    })
    public ResponseEntity<Person> partialUpdatePerson(
            @Parameter(description = "ID da pessoa") @PathVariable Long id,
            @RequestBody Person person) {
        return ResponseEntity.ok(personService.partialUpdatePerson(id, person));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma pessoa",
            description = "Remove uma pessoa existente pelo ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Pessoa removida com sucesso"),
            @ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
    })
    public ResponseEntity<Void> deletePerson(
            @Parameter(description = "ID da pessoa") @PathVariable Long id) {
        personService.deletePerson(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/age")
    @Operation(summary = "Calcula a idade de uma pessoa",
            description = "Calcula a idade da pessoa em dias, meses ou anos.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Idade calculada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Formato de saída inválido"),
            @ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
    })
    public ResponseEntity<Long> calculateAge(
            @Parameter(description = "ID da pessoa") @PathVariable Long id,
            @Parameter(description = "Formato de saída ('days', 'months' ou 'years')", required = true)
            @RequestParam String output) {
        return ResponseEntity.ok(personService.calculateAge(id, output));
    }

    @GetMapping("/{id}/salary")
    @Operation(summary = "Calcula o salário de uma pessoa",
            description = "Calcula o salário da pessoa com base no tempo de empresa.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Salário calculado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Formato de saída inválido"),
            @ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
    })
    public ResponseEntity<BigDecimal> calculateSalary(
            @Parameter(description = "ID da pessoa") @PathVariable Long id,
            @Parameter(description = "Formato de saída ('full' ou 'min')", required = true)
            @RequestParam String output) {
        return ResponseEntity.ok(personService.calculateSalary(id, output));
    }

    @ExceptionHandler(ResponseStatusException.class)
    private ResponseEntity<Object> handleResponseStatusException(ResponseStatusException ex) {
        Map<String, Object> body = new HashMap<>();
        body.put("mensagem", ex.getReason());
        body.put("timestamp", LocalDateTime.now());
        body.put("status", ex.getStatusCode().value());

        return new ResponseEntity<>(body, ex.getStatusCode());
    }
}