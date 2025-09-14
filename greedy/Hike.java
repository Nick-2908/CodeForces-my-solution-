import java.util.*;

public class Hike{
    public static int findHike(Scanner sc){
        int n=sc.nextInt();
        int k=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            int temp=sc.nextInt();
            a[i]=temp;
        }
        int i=0;
        int zeroCount=0;
        int count=0;

        while(i<n){
            if(a[i]==0){
                zeroCount++;
                if(zeroCount==k){
                    count++;
                    zeroCount=0;
                    i++;
                }
            }else{
                zeroCount=0;
            }
            i++;
        }
        return count;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            System.out.println(findHike(sc));
        }
    }
}