package JavaConstructorsAndInstance.Level2;

class SavingsAccount extends BankAccount {

    double interestRate;

    SavingsAccount(int accountNumber, String accountHolder, double balance, double interestRate) {
        super(accountNumber, accountHolder, balance);
        this.interestRate = interestRate;
    }

    void displayAccountDetails() {

        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolder);
        System.out.println("Interest Rate: " + interestRate);

        System.out.println("Balance: " + getBalance());
        System.out.println("-----------------------------");
    }
}