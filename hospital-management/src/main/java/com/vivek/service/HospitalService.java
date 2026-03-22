package com.vivek.service;

import com.vivek.entity.*;
import com.vivek.repository.*;

public class HospitalService {

    AppointmentRepository repo = new AppointmentRepository();

    public void bookAppointment(Appointment a) {
        repo.save(a);
    }

    public void getAppointments(int doctorId) {
        repo.findByDoctor(doctorId)
            .forEach(x -> System.out.println("Appointment ID: " + x.getId()));
    }
}