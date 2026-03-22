package com.vivek.entity;

import jakarta.persistence.*;

@Entity
public class Ticket {

    @Id
    @GeneratedValue
    private int id;

    @ManyToOne
    private Theater theater;

    private int seatNumber;

    private boolean booked;

    public int getSeatNumber() { return seatNumber; }

    public void setSeatNumber(int seatNumber) {
        this.seatNumber = seatNumber;
    }

    public void setTheater(Theater theater) {
        this.theater = theater;
    }

    public boolean isBooked() { return booked; }

    public void setBooked(boolean booked) {
        this.booked = booked;
    }
}