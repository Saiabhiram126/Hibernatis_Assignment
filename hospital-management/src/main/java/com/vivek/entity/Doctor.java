package com.vivek.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Doctor {

    @Id @GeneratedValue
    private int id;

    private String name;

    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<Appointment> appointments = new ArrayList<>();

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}