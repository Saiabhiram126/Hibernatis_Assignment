package com.vivek.service;

import com.vivek.entity.*;
import com.vivek.repository.*;
import java.util.*;

public class MovieService {

    private MovieRepository movieRepo = new MovieRepository();
    private TheaterRepository theaterRepo = new TheaterRepository();
    private TicketRepository ticketRepo = new TicketRepository();

    public void addMovie(Movie m) {
        movieRepo.save(m);
    }

    public void addTheater(Theater t) {
        theaterRepo.save(t);
    }

    public void bookTicket(Ticket t) {
        t.setBooked(true);
        ticketRepo.save(t);
    }

    public void getTicketsByMovie(String movieName) {
        ticketRepo.findByMovie(movieName)
                .forEach(t -> System.out.println("Seat: " + t.getSeatNumber()));
    }

    public void showAvailableSeats(Theater t) {
        t.getTickets().stream()
                .filter(ticket -> !ticket.isBooked())
                .forEach(ticket -> System.out.println("Available Seat: " + ticket.getSeatNumber()));
    }
}