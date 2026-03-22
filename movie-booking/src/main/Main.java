package com.vivek;

import com.vivek.entity.*;
import com.vivek.service.*;

public class Main {

    public static void main(String[] args) {

        MovieService service = new MovieService();

        Movie movie = new Movie();
        movie.setName("RRR");

        Theater theater = new Theater();
        theater.setName("PVR");

        Ticket t1 = new Ticket();
        t1.setSeatNumber(1);
        t1.setTheater(theater);

        service.addMovie(movie);
        service.addTheater(theater);

        service.bookTicket(t1);

        System.out.println("🎬 Ticket booked successfully!");
    }
}