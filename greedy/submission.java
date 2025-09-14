import java.util.*;

public class submission {
    public static int findScore(Scanner sc) {
        int ans = 0;
        int z = 0; // zeros
        int o = 0; // ones

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            int temp = sc.nextInt();
            if (temp == 0) {
                z++;
            } else if (temp == 1) {
                o++;
            }
            ans += temp;
        }

        ans = ans + (Math.min(z, o) * 2) - Math.min(z, o);
        if (z > o) {
            ans += z - o;
        }
        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(findScore(sc));
        }
        sc.close();
    }
}
