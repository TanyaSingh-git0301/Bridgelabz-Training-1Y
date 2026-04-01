package assignment13;

class BankAccount implements Runnable {

    String name;
    String type;

    public BankAccount(String name, String type) {
        this.name = name;
        this.type = type;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 3; i++) {
                System.out.println(name + " (" + type +
                        ") is checking balance | Priority: " +
                        Thread.currentThread().getPriority());

                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
    }
}

public class BankSimulation {
    public static void main(String[] args) {

        BankAccount user1 = new BankAccount("Aman", "Premium");
        BankAccount user2 = new BankAccount("Riya", "Regular");
        BankAccount user3 = new BankAccount("John", "Basic");

        Thread t1 = new Thread(user1);
        Thread t2 = new Thread(user2);
        Thread t3 = new Thread(user3);

        t1.setPriority(10);
        t2.setPriority(5);
        t3.setPriority(1);

        t1.start();
        t2.start();
        t3.start();
    }
}