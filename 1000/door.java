import java.util.*;

public class door {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            int L = sc.nextInt();
            int R = sc.nextInt();

            int inter = Math.min(r, R) - Math.max(l, L) + 1;//2
            int ans = inter - 1;//1

            if (inter <= 0) {
                ans = 1;
            } else {
                if (l != L) ans++;
                if (r != R) ans++;
            }

            System.out.println(ans);
        }
    }
}
