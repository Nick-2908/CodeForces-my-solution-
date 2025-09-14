import java.util.*;

public class matrix{
    public static String Square(Scanner sc){
        int n=sc.nextInt();
        int c=sc.nextInt();
        int d=sc.nextInt();

        int b[]=new int[n*n];
        for(int i=0;i<n*n;i++) b[i]=sc.nextInt();
        b.sort();

        for(int i=1;i<n*n-2;i++){
            if(b[i+1]-b[i]!=c){
                return "no";
            }if(b[i+2]-b[i]!=d){
                return "no";
            }
        }
        return "yes";
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();

        while(t-->0){
            System.out.println(Square(sc));
        }

    }
}