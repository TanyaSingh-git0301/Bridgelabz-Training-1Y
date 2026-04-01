package assignment13;

class Activity implements Runnable {

    String name;
    int startDelay;
    int workTime;

    public Activity(String name, int startDelay, int workTime) {
        this.name = name;
        this.startDelay = startDelay;
        this.workTime = workTime;
    }

    @Override
    public void run() {
        try {
            Thread t = Thread.currentThread();

            System.out.println(name + " State: " + t.getState());

            Thread.sleep(startDelay);

            System.out.println(name + " Started | State: " + t.getState());

            Thread.sleep(workTime);

            System.out.println(name + " Completed | State: " + t.getState());

        } catch (InterruptedException e) {
            System.out.println(name + " interrupted");
        }
    }
}

public class ExamHallManagement {
    public static void main(String[] args) {

        Activity entry = new Activity("Student Entry", 0, 8000);
        Activity question = new Activity("Question Paper Distribution", 5000, 3000);
        Activity attendance = new Activity("Attendance Marking", 10000, 3000);
        Activity collection = new Activity("Answer Sheet Collection", 15000, 3000);

        Thread t1 = new Thread(entry);
        Thread t2 = new Thread(question);
        Thread t3 = new Thread(attendance);
        Thread t4 = new Thread(collection);

        t2.setPriority(10);
        t3.setPriority(8);
        t4.setPriority(7);
        t1.setPriority(5);

        System.out.println("Before start:");
        System.out.println("Entry: " + t1.getState());
        System.out.println("Question: " + t2.getState());
        System.out.println("Attendance: " + t3.getState());
        System.out.println("Collection: " + t4.getState());

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            while (t1.isAlive() || t2.isAlive() || t3.isAlive() || t4.isAlive()) {

                System.out.println("States → Entry: " + t1.getState() +
                        " | Question: " + t2.getState() +
                        " | Attendance: " + t3.getState() +
                        " | Collection: " + t4.getState());

                Thread.sleep(2000);
            }
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted");
        }

        System.out.println("All activities completed.");
    }
}