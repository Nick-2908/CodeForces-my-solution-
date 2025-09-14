import java.util.*;

public class oneDigit {
    public static char findMin(Scanner sc) {
        int n = sc.nextInt();
        String s = String.valueOf(n); 

        char min = '9'; 

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < min) {
                min = s.charAt(i);
            }
        }

        return min;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(findMin(sc));
        }
        sc.close();
    }
}
