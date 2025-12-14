package org.example.backend2.dto;

public class AccessLevelDto {

    private String id;
    private String name;

    public AccessLevelDto() {}

    public AccessLevelDto(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
