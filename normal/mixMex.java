import java.util.*;


public class mixMex{
    public static String findMex(Scanner sc){
        int n=sc.nextInt();
        Set<Integer> s=new HashSet<Integer>();
        for(int i=0;i<n;i++){
            int temp=sc.nextInt();
            s.add(temp);
        }

        s.remove(-1);
        if(s.size()<=1 && !s.contains(0)){
            return "yes";
        }
        return "no";
    


    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            System.out.println(findMex(sc));
        }
    }
}