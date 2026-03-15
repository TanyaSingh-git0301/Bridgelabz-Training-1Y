package JavaConstructorsAndInstance.Level2;

public class VehicleRunner {

    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("Rahul", "Car");
        Vehicle v2 = new Vehicle("Priya", "Bike");

        v1.displayVehicleDetails();
        v2.displayVehicleDetails();

        Vehicle.updateRegistrationFee(7000);

        System.out.println("After updating registration fee:");

        v1.displayVehicleDetails();
        v2.displayVehicleDetails();
    }
}