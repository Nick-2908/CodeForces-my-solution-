import java.util.*;

public class TrippiTropi {

    public static String trippiToppi(String s1, String s2) {
        if (s1.length() > 0) {
            s2 = s2 + s1.charAt(0); 
        }
        for (int i = 0; i < s1.length(); i++) {
            char curr = s1.charAt(i);
            if (curr == ' ' && i + 1 < s1.length()) {
                s2 = s2 + s1.charAt(i + 1);
            }
        }
        return s2;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        sc.nextLine(); 

        for (int i = 0; i < t; i++) {
            String s2 = "";
            String s1 = sc.nextLine();
            System.out.println(trippiToppi(s1, s2));
        }

        sc.close();
    }
}
