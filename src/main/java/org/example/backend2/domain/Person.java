package org.example.backend2.domain;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class Person {

    private String id;
    private String name;
    private String surname;
    private LocalDate birthDate;
    private LocalDate employmentDate;
    private Department department;
    private AccessLevel accessLevel;
    private LocalDate createdDate;
    private LocalDate changedDate;

    private List<PersonHistory> history;
    private List<RentalHistory> rentalHistory;
    public List<PersonHistory> getHistory() {
        return history;
    }

    public void setHistory(List<PersonHistory> history) {
        this.history = history;
    }

    public List<RentalHistory> getRentalHistory() {
        return rentalHistory;
    }

    public void setRentalHistory(List<RentalHistory> rentalHistory) {
        this.rentalHistory = rentalHistory;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }

    public LocalDate getBirthDate() { return birthDate; }
    public void setBirthDate(LocalDate birthDate) { this.birthDate = birthDate; }

    public LocalDate getEmploymentDate() { return employmentDate; }
    public void setEmploymentDate(LocalDate employmentDate) {
        this.employmentDate = employmentDate;
    }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) {
        this.department = department;
    }

    public AccessLevel getAccessLevel() { return accessLevel; }
    public void setAccessLevel(AccessLevel accessLevel) {
        this.accessLevel = accessLevel;
    }

    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public LocalDate getChangedDate() { return changedDate; }
    public void setChangedDate(LocalDate changedDate) {
        this.changedDate = changedDate;
    }
}
