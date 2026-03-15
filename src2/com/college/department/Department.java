package com.college.department;

import static java.lang.Math.*;

public class Department {

    private String deptName;
    private int totalStudents;

    public Department(String deptName, int totalStudents) {
        this.deptName = deptName;
        this.totalStudents = totalStudents;
    }

    public void displayDepartment() {
        System.out.println("Department: " + deptName);
        System.out.println("Total Students: " + totalStudents);

        // Example using static import
        System.out.println("Estimated Resource Factor: " + sqrt(totalStudents));
    }
}