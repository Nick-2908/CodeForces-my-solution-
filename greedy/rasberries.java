import java.util.*;

public class rasberries {
    public static int minOp(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        
        // Check if any number is already divisible by k
        for (int i = 0; i < n; i++) {
            if (a[i] % k == 0) return 0;
        }
        
        if (k == 2 || k == 3 || k == 5) {
            // For prime k, find minimum operations to make any one number divisible by k
            int minOps = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                int remainder = a[i] % k;
                minOps = Math.min(minOps, k - remainder);
            }
            return minOps;
        }
        
        if (k == 4) {
            // Case 1: Make one number divisible by 4
            int minOpsOneNumber = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                int remainder = a[i] % 4;
                minOpsOneNumber = Math.min(minOpsOneNumber, 4 - remainder);
            }
            
            // Special case: if n=1, only option is to make the single number divisible by 4
            if (n == 1) {
                return minOpsOneNumber;
            }
            
            // Case 2: Make at least 2 numbers even (for n >= 2)
            // Count current even numbers
            int evenCount = 0;
            for (int i = 0; i < n; i++) {
                if (a[i] % 2 == 0) evenCount++;
            }
            
            // Operations needed to have at least 2 even numbers
            int minOpsEvenNumbers = Math.max(0, 2 - evenCount);
            
            // Return minimum of both strategies
            return Math.min(minOpsOneNumber, minOpsEvenNumbers);
        }
        
        return -1; // Should not reach here for valid inputs
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(minOp(sc));
        }
        sc.close();
    }
}