import java.util.*;

public class gorilla {
    public static int passGorilla(Scanner sc) {
        int n = sc.nextInt();
        int k = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        
        // Sort the array to group identical elements
        Arrays.sort(a);
        
        // Count frequencies of each unique element
        List<Integer> cnt = new ArrayList<>();
        cnt.add(1);
        for (int i = 1; i < n; i++) {
            if (a[i] == a[i - 1]) {
                cnt.set(cnt.size() - 1, cnt.get(cnt.size() - 1) + 1);
            } else {
                cnt.add(1);
            }
        }
        
        // Sort frequencies in ascending order
        Collections.sort(cnt);
        
        int m = cnt.size();
        
        // Try to remove complete groups starting from smallest
        for (int i = 0; i < m - 1; i++) {
            if (cnt.get(i) > k) {
                return m - i;
            }
            k -= cnt.get(i);
        }
        
        return 1;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            System.out.println(passGorilla(sc));
        }
        sc.close();
    }
}