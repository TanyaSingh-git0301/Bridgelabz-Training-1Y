package JavaConstructorsAndInstance.Level2;

public class BankRunner {

    public static void main(String[] args) {

        SavingsAccount acc = new SavingsAccount(
                10101, "Rahul Sharma", 50000, 4.5);

        acc.displayAccountDetails();

        acc.setBalance(60000);

        System.out.println("Updated Balance: " + acc.getBalance());
    }
}