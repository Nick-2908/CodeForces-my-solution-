import java.util.*;

public class matrix {
    public static String Square(Scanner sc) {
        int n = sc.nextInt();
        long c = sc.nextLong();
        long d = sc.nextLong();

        long[] a = new long[n * n];
        for (int i = 0; i < n * n; i++) {
            a[i] = sc.nextLong();
        }
        Arrays.sort(a);

        long[] b = new long[n * n];
        b[0] = a[0];

        // Fill the first row
        for (int j = 1; j < n; j++) {
            b[j] = b[j - 1] + c;
        }

        // Fill remaining rows
        for (int i = 1; i < n; i++) {
            for (int j = 0; j < n; j++) {
                b[i * n + j] = b[(i - 1) * n + j] + d;
            }
        }

        Arrays.sort(b);

        return Arrays.equals(a, b) ? "Yes" : "No";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(Square(sc));
        }
    }
}
