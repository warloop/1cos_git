package org.example.backend2.domain;



import java.time.LocalDate;

public class RentalHistory {

    private String id;
    private LocalDate createdDate;
    private Person person;
    private Device device;
    private Action action;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public Person getPerson() { return person; }
    public void setPerson(Person person) { this.person = person; }

    public Device getDevice() { return device; }
    public void setDevice(Device device) { this.device = device; }

    public Action getAction() { return action; }
    public void setAction(Action action) { this.action = action; }
}
