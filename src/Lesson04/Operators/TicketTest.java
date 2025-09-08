package Lesson04.Operators;

import java.util.Scanner;

public class TicketTest {
    public static void main(String[] args) {
        test();
    }
    public static void test()
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Hvor gammel er du? ");
        int age = input.nextInt();

        System.out.print("Har du billet? (true/false) ");
        boolean hasTicket = input.nextBoolean();

        Ticket ticket = new Ticket(age, hasTicket);

        System.out.println(ticket.canEnter());

        input.close();

    }
}
