package com.vivek.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Theater {

    @Id
    @GeneratedValue
    private int id;

    private String name;

    @ManyToMany(mappedBy = "theaters")
    private List<Movie> movies = new ArrayList<>();

    @OneToMany(mappedBy = "theater")
    private List<Ticket> tickets = new ArrayList<>();

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public List<Ticket> getTickets() { return tickets; }
}