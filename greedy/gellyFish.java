import java.util.*;

public class gellyFish{
    public static String findWinner(Scanner sc){
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();
        String s1="Gellyfish";
        String s2="Flower";

        int flowerMin=Math.min(b,d);
        int gellyMin=Math.min(a,c);
        

        if(gellyMin>=flowerMin){
            return s1;
        }
        return s2;
        
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            System.out.println(findWinner(sc));
        }
    }
}