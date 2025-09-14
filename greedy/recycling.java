import java.util.*;

public class recycling{
    public static int findCoin(Scanner sc){
        int n=sc.nextInt();
        int c=sc.nextInt();
        

        ArrayList<Integer> a=new ArrayList<>();

        for(int i=0;i<n;i++){
            a.add(sc.nextInt());
        }
        Collections.sort(a);

        return finalCoin(a,n,c);
    }


    public static int finalCoin(ArrayList<Integer>a ,int len,int c){
       //step 1:kill the one from last which is in range and double the elements of the array
       int i=len-1;

       while(i>=0){
            //comes in range case:
            if(a.get(i)<=c){
                a.remove(i);
                //double the elements of array
                for (int k = 0; k < a.size(); k++) {
                        a.set(k, a.get(k) * 2);
                    }
            
            }
            i--;
       }

       return a.size();

        
        
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        while(t-->0){
            System.out.println(findCoin(sc));
        }
    }
}