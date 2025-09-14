import java.util.*;

public class theatreSquare{
    public static long maxTiles(Scanner sc){
    long a=sc.nextLong();
    long b=sc.nextLong();
    long n=sc.nextLong();
    long finalTiles=0;
    long n_sq=n*n;
    long area=0;

    long x=(a/n)*n;
    long y=(b/n)*n;

        finalTiles=(x*y)/n_sq;
        area=area+x*y;
        if(n==1){
            return a*b;
        }
        if(b-y>0){
            finalTiles=finalTiles+(a/n);
            area=area+(b-y)*x;
        }if(a-x>0){
            finalTiles=finalTiles+(b/n);
            area=area+(a-x)*y;
        }
    long totalArea=a*b;
        if(totalArea-area!=0){
            return finalTiles+1;
        }
        return finalTiles;



    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println(maxTiles(sc));

    }
}