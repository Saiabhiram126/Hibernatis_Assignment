package com.vivek.entity;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Student {

    @Id
    @GeneratedValue
    private int id;

    private String name;

    @ManyToMany
    private List<Course> courses = new ArrayList<>();

    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public List<Course> getCourses() { return courses; }
}