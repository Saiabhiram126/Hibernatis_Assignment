package com.vivek.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Manager {

    @Id
    @GeneratedValue
    private int id;

    private String name;

    @OneToMany(mappedBy = "manager", cascade = CascadeType.ALL)
    private List<Employee> employees = new ArrayList<>();

    public int getId() { return id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Employee> getEmployees() { return employees; }
}