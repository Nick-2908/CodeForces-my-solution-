import java.util.*;

public class twoThree{
    public static void findB(Scanner sc){
        int n = sc.nextInt();
        int a[] = new int[n];
        for(int i = 0; i < n; i++){
            a[i] = sc.nextInt();
        }
        
        // Create map to store indices where each value appears
        Map<Integer, List<Integer>> indicesMap = new HashMap<>();
        for(int i = 0; i < n; i++){
            indicesMap.computeIfAbsent(a[i], k -> new ArrayList<>()).add(i);
        }
        
        // Count how many values appear at least twice
        int count = 0;
        for(List<Integer> indices : indicesMap.values()){
            if(indices.size() >= 2){
                count++;
            }
        }
        
        if(count < 2){
            System.out.println("-1");
            return;
        }
        
        // Initialize result array with all 1s
        int b[] = new int[n];
        Arrays.fill(b, 1);
        
        // Assign labels 2 and 3 to first occurrence of first two values that appear multiple times
        int label = 2;
        for(Map.Entry<Integer, List<Integer>> entry : indicesMap.entrySet()){
            if(entry.getValue().size() >= 2){
                // Assign current label to first occurrence of this value
                b[entry.getValue().get(0)] = label;
                label++;
                if(label > 3) break; // We only need to assign 2 and 3
            }
        }
        
        // Print result
        for(int i = 0; i < n; i++){
            System.out.print(b[i] + " ");
        }
        System.out.println();
    }
    
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0){
            findB(sc);
        }
    }
}