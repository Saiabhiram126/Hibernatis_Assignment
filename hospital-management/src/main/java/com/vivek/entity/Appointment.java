package com.vivek.entity;

import jakarta.persistence.*;

@Entity
public class Appointment {

    @Id @GeneratedValue
    private int id;

    private String date;

    @ManyToOne
    private Doctor doctor;

    @ManyToOne
    private Patient patient;

    public int getId() { return id; }

    public void setDate(String date) { this.date = date; }

    public void setDoctor(Doctor doctor) { this.doctor = doctor; }

    public void setPatient(Patient patient) { this.patient = patient; }
}