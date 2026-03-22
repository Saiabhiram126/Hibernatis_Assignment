package com.vivek;

import com.vivek.entity.*;
import com.vivek.service.*;

public class Main {
    public static void main(String[] args) {

        Doctor d = new Doctor();
        d.setName("Dr. Rao");

        Patient p = new Patient();
        p.setName("Vivek");

        Appointment a = new Appointment();
        a.setDoctor(d);
        a.setPatient(p);
        a.setDate("2026-03-21");

        HospitalService service = new HospitalService();
        service.bookAppointment(a);

        service.getAppointments(d.getId());
    }
}