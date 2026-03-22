package com.vivek;

import com.vivek.entity.*;
import com.vivek.service.*;

public class Main {

    public static void main(String[] args) {

        CollegeService service = new CollegeService();

        Student s = new Student();
        s.setName("Vivek");

        Course c = new Course();
        c.setName("AI");

        Faculty f = new Faculty();
        f.setName("Dr. Rao");

        service.addStudent(s);
        service.addCourse(c);
        service.addFaculty(f);

        service.enrollStudent(s, c);
        service.assignFaculty(c, f);

        System.out.println("✅ College system running!");
    }
}