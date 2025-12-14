package org.example.backend2.domain;


import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor

public class Department {

    private String id;
    private DepartmentName departmentName;
    private Site site;
    private String room;
    private Integer floor;

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public DepartmentName getDepartmentName() { return departmentName; }
    public void setDepartmentName(DepartmentName departmentName) {
        this.departmentName = departmentName;
    }

    public Site getSite() { return site; }
    public void setSite(Site site) { this.site = site; }

    public String getRoom() { return room; }
    public void setRoom(String room) { this.room = room; }

    public Integer getFloor() { return floor; }
    public void setFloor(Integer floor) { this.floor = floor; }
}
