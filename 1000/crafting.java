import java.util.*;

public class crafting {
    public static String sum(Scanner sc) {
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] b = new int[n];
        
        for(int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        
        int bad = -1;              // Index of material with deficit
        int margin = Integer.MAX_VALUE;  // Minimum surplus among non-deficit materials
        int need = 0;              // Amount of deficit
        boolean reject = false;    // Multiple deficits flag
        
        for(int i = 0; i < n; i++) {
            b[i] = sc.nextInt();
            
            if(a[i] < b[i]) {
                // Material i has deficit
                if(bad != -1) {
                    // Already found one deficit, now we have multiple
                    reject = true;
                }
                bad = i;
                need = b[i] - a[i];
            } else {
                // Material i has surplus or exact amount
                margin = Math.min(margin, a[i] - b[i]);
            }
        }
        
        if(reject) {
            return "NO";
        } else {
            return ((margin >= need) ? "YES" : "NO");
        }
    }
    
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0) {
            System.out.println(sum(sc));
        }
    }
}