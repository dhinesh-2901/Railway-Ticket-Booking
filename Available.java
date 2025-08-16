public class Available {
    void DisplayAvailableTickets(char[] conformed) {
        int l = 0, m = 0, u = 0, r = 0;

        // Count already booked berths
        for(int i=0; i<conformed.length; i++) {
            if(conformed[i]=='l') l++;
            else if(conformed[i]=='m') m++;
            else if(conformed[i]=='u') u++;
            else if(conformed[i]=='r') r++;
        }

        int totalPerType = conformed.length-5 / 4; // equally divide 8 seats

        System.out.println("Available berths:");
        System.out.println("Lower: " + (totalPerType - l));
        System.out.println("Middle: " + (totalPerType - m));
        System.out.println("Upper: " + (totalPerType - u));
        System.out.println("Reserved: " + (totalPerType - r));
    }
}
