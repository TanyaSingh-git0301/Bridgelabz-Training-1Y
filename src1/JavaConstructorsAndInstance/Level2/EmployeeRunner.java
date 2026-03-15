package JavaConstructorsAndInstance.Level2;

public class EmployeeRunner {

    public static void main(String[] args) {

        Manager m = new Manager(101, "IT", 70000, "Senior Manager");

        m.displayManagerDetails();

        m.setSalary(80000);

        System.out.println("Updated Salary: " + m.getSalary());
    }
}