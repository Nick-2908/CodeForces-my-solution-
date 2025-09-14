import java.util.*;

public class difficultContest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int tc = sc.nextInt();
        
        while (tc-- > 0) {
            String s = sc.next();
            
         
            char[] arr = s.toCharArray();
            Arrays.sort(arr);
            
            
            StringBuilder sb = new StringBuilder(new String(arr));
            sb.reverse();
            
            System.out.println(sb);
        }
    }
}
