package JavaClassAndObject.Level2;

import java.util.Scanner;

public class MovieTicketSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MovieTicket ticket = new MovieTicket();

        System.out.print("Enter Movie Name: ");
        String movie = sc.nextLine();

        System.out.print("Enter Seat Number: ");
        int seat = sc.nextInt();

        System.out.print("Enter Ticket Price: ");
        double price = sc.nextDouble();

        ticket.bookTicket(movie, seat, price);

        ticket.displayTicketDetails();

        sc.close();
    }
}