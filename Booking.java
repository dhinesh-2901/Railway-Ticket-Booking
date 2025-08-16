import java.util.ArrayList;
import java.util.Scanner;

public class Booking {
    void BookTicket(char[] conformed, String[] name, int[] age, Scanner sc, ArrayList<String> wait) {
        System.out.println("Enter your seat preference (L/M/U/R):");
        char seat = Character.toLowerCase(sc.nextLine().charAt(0)); // handle L or l

        // Fixed: exact seat limits
        int totalLower = 2, totalMiddle = 2, totalUpper = 2, totalRac = 2;

        int l = 0, m = 0, u = 0, r = 0;
        for (int i = 0; i < conformed.length; i++) {
            if (conformed[i] == 'l') l++;
            else if (conformed[i] == 'm') m++;
            else if (conformed[i] == 'u') u++;
            else if (conformed[i] == 'r') r++;
        }

        if (seat == 'l') {
            if (l < totalLower) {
                for (int i = 0; i < totalLower; i++) {
                    if (conformed[i] == ' ') {
                        System.out.println("Enter your name, age:");
                        name[i] = sc.nextLine();
                        age[i] = sc.nextInt();
                        sc.nextLine();
                        conformed[i] = 'l';
                        System.out.println("Lower berth booked successfully!");
                        return;
                    }
                }
            } else {
                if (wait.size() < 5) {
                    System.out.println("No Lower seat available. Added to waiting list.");
                    System.out.println("Enter your name, age:");
                    wait.add("l");
                    wait.add(sc.nextLine());
                    wait.add(sc.nextInt() + " ");
                    sc.nextLine();
                }
            }
        }
        else if (seat == 'm') {
            if (m < totalMiddle) {
                for (int i = totalLower; i < totalLower + totalMiddle; i++) {
                    if (conformed[i] == ' ') {
                        conformed[i] = 'm';
                        System.out.println("Enter your name, age:");
                        name[i] = sc.nextLine();
                        age[i] = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Middle berth booked successfully!");
                        return;
                    }
                }
            } else {
                if (wait.size() < 5) {
                    System.out.println("No Middle seat available. Added to waiting list.");
                    System.out.println("Enter your name, age:");
                    wait.add("m");
                    wait.add(sc.nextLine());
                    wait.add(sc.nextInt() + " ");
                    sc.nextLine();
                }
            }
        }
        else if (seat == 'u') {
            if (u < totalUpper) {
                for (int i = totalLower + totalMiddle; i < totalLower + totalMiddle + totalUpper; i++) {
                    if (conformed[i] == ' ') {
                        conformed[i] = 'u';
                        System.out.println("Enter your name, age:");
                        name[i] = sc.nextLine();
                        age[i] = sc.nextInt();
                        sc.nextLine();
                        System.out.println("Upper berth booked successfully!");
                        return;
                    }
                }
            } else {
                if (wait.size() < 5) {
                    System.out.println("No Upper seat available. Added to waiting list.");
                    System.out.println("Enter your name, age:");
                    wait.add("u");
                    wait.add(sc.nextLine());
                    wait.add(sc.nextInt() + " ");
                    sc.nextLine();
                }
            }
        }
        else if (seat == 'r') {
            if (r < totalRac) {
                for (int i = totalLower + totalMiddle + totalUpper; i < conformed.length; i++) {
                    if (conformed[i] == ' ') {
                        conformed[i] = 'r';
                        System.out.println("Enter your name, age:");
                        name[i] = sc.nextLine();
                        age[i] = sc.nextInt();
                        sc.nextLine();
                        System.out.println("RAC berth booked successfully!");
                        return;
                    }
                }
            } else {
                if (wait.size() < 5) {
                    System.out.println("No RAC seat available. Added to waiting list.");
                    System.out.println("Enter your name, age:");
                    wait.add("r");
                    wait.add(sc.nextLine());
                    wait.add(sc.nextInt() + " ");
                    sc.nextLine();
                }
            }
        }
        else {
            System.out.println("Invalid seat type entered.");
        }
    }
}
