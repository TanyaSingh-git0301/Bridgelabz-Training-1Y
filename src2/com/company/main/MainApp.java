package com.company.main;

import com.company.hr.Employee;      // Single import
import com.company.payroll.*;        // On-demand import

public class MainApp {

    public static void main(String[] args) {

        Employee emp = new Employee(101, "Rahul", "IT", 50000);

        System.out.println("Employee Details:");
        emp.displayEmployee();

        System.out.println("\nCalculating Bonus...");

        Payroll p = new Payroll();
        p.calculateBonus(emp);

        System.out.println("\nFinal Employee Details:");
        emp.displayEmployee();
    }
}