package com.learning.firstSpringBoot.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
//import jakarta.persistence.Table;

@Entity
//@Table(name = "users")
public class UserData {

    private String name;
    private String dep;

    @Id
    private Long empId;

    public UserData() {
    }

    public UserData(String name, String dep, Long empId) {
        this.name = name;
        this.dep = dep;
        this.empId = empId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDep() {
        return dep;
    }

    public void setDep(String dep) {
        this.dep = dep;
    }

    public Long getEmpId() {
        return empId;
    }

    public void setEmpId(Long empId) {
        this.empId = empId;
    }

    @Override
    public String toString() {
        return "UserData{" +
                "name='" + name + '\'' +
                ", dep='" + dep + '\'' +
                ", empId=" + empId +
                '}';
    }
}
