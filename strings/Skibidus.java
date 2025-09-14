import java.util.*;

public class Skibidus{
    public static int skibidus(String str,int s){
        //base case
        if(s==1){
            return 1;
        }
        int n=s-1;
        StringBuilder sb=new StringBuilder(str);
        while(n>0){
            if(sb.charAt(n)==sb.charAt(n-1)){
                return 1;
             }
            n--;
        }
        return str.length();
        }
        

    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        sc.nextLine();
        for(int i=0;i<t;i++){
            String str;
            str=sc.nextLine();
            System.out.println(skibidus(str,str.length()));
        }
        sc.close();
    }
}