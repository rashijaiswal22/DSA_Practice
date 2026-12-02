package Array;

import java.util.*;
// O(nlog n), O(1)
public class KthLargestelement {
    static int klarge(Integer arr[], int k){
        Arrays.sort(arr, Collections.reverseOrder());
        return arr[k-1];
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter size = ");
        int size = sc.nextInt();
        if(size < 2) { return;}
        Integer arr[] = new Integer[size];
        System.out.println("Enter elements of array");
        for(int i =0;i < size;i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter k = ");
        int k = sc.nextInt();
        int a = klarge(arr,k);
        
            System.out.println(a+ "is k largest ");
        

    }
    
}
