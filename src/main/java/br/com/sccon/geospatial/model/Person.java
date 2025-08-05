package br.com.sccon.geospatial.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(description = "Detalhes da pessoa")
public class Person {

    @Schema(description = "Identificador único da pessoa", example = "1")
    private Long id;

    @Schema(description = "Nome completo da pessoa", example = "José da Silva")
    private String name;

    @Schema(description = "Data de nascimento da pessoa", example = "06/04/2000")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate dateOfBirth;

    @Schema(description = "Data de admissão da pessoa na empresa", example = "10/05/2020")
    @JsonFormat(pattern = "dd/MM/yyyy")
    private LocalDate admissionDate;

    public Person(Long id, String name, LocalDate dateOfBirth, LocalDate admissionDate) {
        this.id = id;
        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.admissionDate = admissionDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }
}
