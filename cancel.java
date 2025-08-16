import java.util.*;

public class cancel {
    void CancelTicket(char[] conformed,String[] name,int[] age, Scanner sc,ArrayList<String> wait) {
        System.out.println("Enter your seat type (L/M/U/R) to cancel:");
        char seat = Character.toLowerCase(sc.nextLine().charAt(0)); // convert to lowercase
        System.out.println("Enter your name,age:");
        String b = sc.nextLine();
        int a = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < conformed.length; i++) {
            if (conformed[i] == seat && name[i].equals(b) && age[i] == a) {
                conformed[i] = ' ';  // free the seat
                age[i]=0;
                name[i]=null;
                found = true;
                System.out.println("Ticket cancelled successfully.");
                for(int j=0;j<wait.size();j+=3)
                {
                    if(wait.get(j).charAt(0)==seat)
                    {
                        System.out.println("Notifying waiting list member:");
                        System.out.println("Name: " + wait.get(j+1));
                        System.out.println("Age: " + wait.get(j+2));
                        wait.remove(j);
                        wait.remove(j);
                        wait.remove(j);
                        break;
                    }
                }
                break; // remove this break if you want to cancel all same-type seats
            }
        }

        if (!found) {
            System.out.println("No booking found for the given seat type.");
        }
    }
}
