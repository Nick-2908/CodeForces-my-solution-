import java.util.*;

public class theatreSquare{
    public static int maxTiles(Scanner sc){
        int a=sc.nextInt();
        int b=sc.nextInt();
        int n=sc.nextInt();
        int finalTiles=0;
        int n_sq=n*n;
        int area=0;

        int x=(a/n)*n;
        int y=(b/n)*n;

        finalTiles=(x*y)/n_sq;
        area=area+x*y;

        if(b-y>0){
            finalTiles=finalTiles+(a/n);
            area=area+(b-y)*x;
        }if(a-x>0){
            finalTiles=finalTiles+(b/n);
            area=area+(a-x)*y;
        }
        int totalArea=a*b;
        if(totalArea-area!=0){
            return finalTiles+1;
        }
        return finalTiles;



    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            System.out.println(maxTiles(sc));
        }
    }
}