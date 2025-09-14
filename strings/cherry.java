import java.util.*;

public class cherry{
public static int solve(Scanner sc) {
    int n = sc.nextInt();
    int k = sc.nextInt();
    int[] a = new int[n];
    int[] b = new int[n];
    int s=-1;
    
    
    for (int i = 0; i < n; i++) a[i] = sc.nextInt();
    for (int i = 0; i < n; i++) b[i] = sc.nextInt();
    
    for(int i=0;i<n;i++){
        if(b[i]!=-1){
            if(s==-1){
                s=a[i]+b[i];
            }else{
                if(s!=a[i]+b[i]){
                    return 0;
                }
            }}}

    if(s==-1){
        
        Arrays.sort(a);
        int max=a[n-1]-a[0];
        return k-max+1;
    }
    
    for(int i=0;i<n;i++){
        if(s<a[i] || s-a[i]>k){
            return 0;
        }
    }
    return 1;

}

public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0){
        System.out.println(solve(sc));
    }
}
}