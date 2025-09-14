import java.util.*;

public class differentOne{
    public static String tellMe(Scanner sc){
        int n=sc.nextInt();
        int m=sc.nextInt();
        int k=sc.nextInt();

        long a[]=new long[n];
        long b[]=new long[m];
        
        for(int i=0;i<n;i++) a[i]=sc.nextLong();
        for(int i=0;i<m;i++) b[i]=sc.nextLong();

        
       

    }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            System.out.println(tellMe(sc));
        }
    }
}