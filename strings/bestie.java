import java.util.*;

public class bestie {

    // Euclidean gcd, handles zero/negative cleanly
    public static int findGcd(int x, int y) {
        x = Math.abs(x);
        y = Math.abs(y);
        if (x == 0) return y;
        if (y == 0) return x;
        while (y != 0) {
            int temp = y;
            y = x % y;
            x = temp;
        }
        return x;
    }

    // gcd of the whole array
    public static int gcdArray(int a[], int n) {
        int temp = a[0];
        for (int i = 1; i < n; i++) {
            temp = findGcd(temp, a[i]);  // <- assign the returned gcd back to temp
            
        }
        return temp;
    }

    // returns minimal cost (0..3) as per your logic
    public static int findOp(Scanner sc) {
        int n = sc.nextInt();
        int a[] = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        int g = gcdArray(a, n);
        if (g == 1) return 0;                 // already gcd 1
        if (findGcd(g, n) == 1) return 1;     // operation at i = n
        if (findGcd(g, n - 1) == 1) return 2; // operation at i = n-1
        return 3;                             // need both n and n-1
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(findOp(sc));
        }
        sc.close();
    }
}
