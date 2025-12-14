package org.example.backend2.domain;



import java.time.LocalDate;



public class DepartmentHistory {

    private String id;
    private String meta;
    private LocalDate createdDate;
    private Department department;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getMeta() { return meta; }
    public void setMeta(String meta) { this.meta = meta; }

    public LocalDate getCreatedDate() { return createdDate; }
    public void setCreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public Department getDepartment() { return department; }
    public void setDepartment(Department department) {
        this.department = department;
    }
}


