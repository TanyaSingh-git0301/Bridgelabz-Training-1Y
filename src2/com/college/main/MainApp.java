package com.college.main;

import com.college.student.*;
import com.college.faculty.*;
import com.college.department.*;

public class MainApp {

    public static void main(String[] args) {

        Student s1 = new Student("Rahul", 101, "Computer Science");
        Faculty f1 = new Faculty("Dr. Sharma", "Data Structures");
        Department d1 = new Department("CSE", 120);

        System.out.println("=== College Management System ===\n");

        s1.displayStudent();
        System.out.println();

        f1.displayFaculty();
        System.out.println();

        d1.displayDepartment();
    }
}
