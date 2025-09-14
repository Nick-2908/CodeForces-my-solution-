import java.util.*;

public class letterHome{
    public static int minSteps(Scanner sc){
        //given array will be sorted and last element will be the highest
        int n=sc.nextInt();
        int s=sc.nextInt();
        int a[]=new int[n];
         for(int i=0;i<n;i++){
            int temp=sc.nextInt();
            a[i]=temp;
        }
        
        
        int first=a[0];
        int last=a[n-1];
        int opt1=Math.abs(last-s);
        int opt2=Math.abs(s-first);

        int ans=Math.min(opt1,opt2);
        return ans+last-first;


    }
    
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            System.out.println(minSteps(sc));
        }
    }
}