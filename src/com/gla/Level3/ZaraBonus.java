package com.gla.Level3;

public class ZaraBonus {

    public static double[][] generateEmployeeData(int n) {

        double[][] data = new double[n][2];

        for (int i = 0; i < n; i++) {

            int salary = (int)(Math.random() * 90000) + 10000;
            int years = (int)(Math.random() * 10) + 1;

            data[i][0] = salary;
            data[i][1] = years;
        }

        return data;
    }

    public static double[][] calculateBonus(double[][] data) {

        int n = data.length;
        double[][] result = new double[n][3];

        for (int i = 0; i < n; i++) {

            double salary = data[i][0];
            double years = data[i][1];
            double bonus;

            if (years > 5)
                bonus = salary * 0.05;
            else
                bonus = salary * 0.02;

            double newSalary = salary + bonus;

            result[i][0] = salary;
            result[i][1] = bonus;
            result[i][2] = newSalary;
        }

        return result;
    }

    public static void display(double[][] data, double[][] result) {

        double totalOld = 0;
        double totalNew = 0;
        double totalBonus = 0;

        System.out.println("Emp\tOld Salary\tYears\tBonus\tNew Salary");

        for (int i = 0; i < data.length; i++) {

            double oldSalary = result[i][0];
            double bonus = result[i][1];
            double newSalary = result[i][2];
            double years = data[i][1];

            totalOld += oldSalary;
            totalNew += newSalary;
            totalBonus += bonus;

            System.out.printf("%d\t%.2f\t\t%.0f\t%.2f\t%.2f\n",
                    (i+1), oldSalary, years, bonus, newSalary);
        }

        System.out.println("\nTotal Old Salary = " + totalOld);
        System.out.println("Total Bonus = " + totalBonus);
        System.out.println("Total New Salary = " + totalNew);
    }

    public static void main(String[] args) {

        int employees = 10;

        double[][] data = generateEmployeeData(employees);

        double[][] result = calculateBonus(data);

        display(data, result);
    }
}