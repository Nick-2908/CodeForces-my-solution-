import java.util.*;

public class LeftDown {
    public static int gcd(int x, int y) {
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    public static int findCoin(Scanner sc) {
        int a = sc.nextInt();
        int b = sc.nextInt();
        int k = sc.nextInt();

        if (a == 0 && b == 0) {
            return 0; // already at origin
        }

        int p = gcd(a, b);
        if (p == 0) p = 1; // avoid division by zero

        int gx = a / p;
        int gy = b / p;

        if (gx <= k && gy <= k) {
            return 1;
        }
        return 2;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(findCoin(sc));
        }
        sc.close();
    }
}
