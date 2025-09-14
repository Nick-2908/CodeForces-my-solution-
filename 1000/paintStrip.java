import java.util.*;

public class paintStrip{
    public static void main(String argss[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            int n=sc.nextInt();
            for (int ans = 1, prev = 1; ; ans++, prev = prev * 2 + 2) {
            if (prev >= n) {
                System.out.println(ans);
                break;
            }
        }
    }
}}