import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean pp = true;

        // ✅ Create once
        char[] conformed = new char[8+5];
        int[] age=new int[8+5];
        String[] name=new String[8+5];
        ArrayList<String> wait=new ArrayList<>();
        Arrays.fill(conformed,' ');

        Booking b = new Booking();
        cancel c = new cancel();
        Available a = new Available();
        Scanner sc = new Scanner(System.in);

        while(pp) {
            System.out.println("1. Booking");
            System.out.println("2. Cancel");
            System.out.println("3. Available Tickets");
            System.out.println("4. Exit");

            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice) {
                case 1: b.BookTicket(conformed,name,age,sc,wait); break;
                case 2: c.CancelTicket(conformed,name,age,sc,wait); break;
                case 3: a.DisplayAvailableTickets(conformed); break;
                case 4: 
                    pp = false;
                    System.out.println("Thank you for applying railway ticket. Have a great journey");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        sc.close();
    }
}
