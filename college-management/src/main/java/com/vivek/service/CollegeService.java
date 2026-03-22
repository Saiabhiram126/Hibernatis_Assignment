package com.vivek.service;

import com.vivek.entity.*;
import com.vivek.repository.*;
import java.util.*;

public class CollegeService {

    private StudentRepository studentRepo = new StudentRepository();
    private CourseRepository courseRepo = new CourseRepository();
    private FacultyRepository facultyRepo = new FacultyRepository();

    public void addStudent(Student s) {
        studentRepo.save(s);
    }

    public void addCourse(Course c) {
        courseRepo.save(c);
    }

    public void addFaculty(Faculty f) {
        facultyRepo.save(f);
    }

    public void enrollStudent(Student s, Course c) {
        s.getCourses().add(c);
        c.getStudents().add(s);
    }

    public void assignFaculty(Course c, Faculty f) {
        c.setFaculty(f);
        f.getCourses().add(c);
    }

    public void getStudentsByCourse(Course c) {
        c.getStudents().forEach(st -> System.out.println(st.getName()));
    }

    public void getCoursesByFaculty(Faculty f) {
        f.getCourses().forEach(course -> System.out.println(course.getName()));
    }
}