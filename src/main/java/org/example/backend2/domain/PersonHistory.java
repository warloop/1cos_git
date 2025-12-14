package org.example.backend2.domain;



import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;

public class PersonHistory {

    private String id;
    private String meta;
    private LocalDate createdDate;
    private Person person;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getMeta() { return meta; }
    public void setMeta(String meta) { this.meta = meta; }

    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }
}
