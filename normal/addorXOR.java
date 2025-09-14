import java.util.*;

public class addorXOR{
    public static int countOp(Scanner sc){
        int a=sc.nextInt();
        int b=sc.nextInt();
        int x=sc.nextInt();
        int y=sc.nextInt();

        //so  we are given two integers a and b where a can be greater than b or less that b 
        //given two operations x and y where x is number of coin you get and y is the number of coins you need to give if you perform xor


        //observations:
        //if you do xor of a number with 1 if the number is odd it will -1 the number if its even it will add +1 to the number

        //if a>b we have no other option rather than to subtract and if a becomes or is  even we cannot minus it so basically no operations performed
        //b>a so we need to add +1 till it is equal to b ,here we need to compare x and y and then when a becomes odd we have no other option rather than to go for x and when a is even and (y>x) we can go for y operations

        int min=0;
        while(a!=b){

            if(a>b){
                if(a%2!=0){
                    a=a^1;
                    min+=y;
                }else{
                    return -1;
                }
            }else{
                if(a%2==0){
                    if(x>=y){
                        a=a^1;
                        min+=y;
                    }if(y>x){
                        a+=1;
                        min+=x;
                    }
                }else{
                    min+=x;
                    a=a+1;
                }
            }

        }
        return min;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            System.out.println(countOp(sc));
        }
    }
}