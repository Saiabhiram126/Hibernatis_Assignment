package com.vivek.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Patient {

    @Id @GeneratedValue
    private int id;

    private String name;

    @OneToMany(mappedBy = "patient", cascade = CascadeType.ALL)
    private List<Appointment> appointments = new ArrayList<>();

    public int getId() { return id; }
    public void setName(String name) { this.name = name; }
}