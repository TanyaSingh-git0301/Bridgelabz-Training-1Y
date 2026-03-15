package JavaConstructorsAndInstance.Level1;

public class CarRentalRunner {

    public static void main(String[] args) {

        CarRental rental1 = new CarRental();
        CarRental rental2 = new CarRental("Rahul", "Toyota Innova", 3, 2500);
        rental1.displayRental();
        rental2.displayRental();
    }
}