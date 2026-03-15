package com.school.util;

import com.school.data.Student;

public class Analyzer {

    public double calculateAverage(Student s) {

        double total = s.getMarks1() + s.getMarks2() + s.getMarks3();
        return total / 3;
    }

    public String findGrade(double average) {

        if (average >= 90)
            return "A";
        else if (average >= 75)
            return "B";
        else if (average >= 60)
            return "C";
        else
            return "D";
    }
}