import java.util.*;

public class lolLovers{
    public static int findLovers(String str){
        if(str.length()==2){
            return 1;
        }
        int i=0;
        int ans=0;

        while(i<str.length()){
            int curr=(int)str.charAt(i);
            ans=ans^curr;
            i++;
        }
        if(ans==0||ans==79||ans==76){
            return -1;
        }
        return 1;
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        System.out.print(findLovers(str));
        sc.close();
    }
}