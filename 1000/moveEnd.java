import java.util.*;

public class moveEnd{
    public static void findMax(Scanner sc){
        int n=sc.nextInt();
        long a[]=new long[n];
        for(int i=0;i<n;i++) a[i]=sc.nextLong();
        
       long psum[]=new long[n+1];
       long pmax[]=new long[n+1];

       psum[0]=0;
       pmax[0]=0;

        

         for(int i = 1; i <= n; i++){
            psum[i] = psum[i - 1] + a[i - 1];
            pmax[i] = Math.max(pmax[i - 1], a[i - 1]);
        }

        for(int k = 1; k <= n; k++){
            //sum of last k-1 elements
            long sumOfLastKMinus1 = psum[n] - psum[n - (k - 1)];
            
           //maximum element in n-k+1 
            long maxFromMovablePositions = pmax[n - k + 1];
            
            //answer=sum of last k-1 elements+ maximum element from the n-k+1 element
            long answer = sumOfLastKMinus1 + maxFromMovablePositions;
            
            System.out.print(answer);
            if(k < n) System.out.print(" ");
        }
        System.out.println();
        


        
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            findMax(sc);
        }
    }
}